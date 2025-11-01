package lotto.validator;

import java.util.regex.Pattern;

public class UserInputValidator {
    private static final String errorPrefix = "[ERROR] ";

    public static void validateUserInput(int purchaseMoney, String winningString, int bonusWinningNumber) {
        validatePurchaseMoney(purchaseMoney);
        validateWinningString(winningString);
        validateBonusWinningNumber(bonusWinningNumber);
    }

    private static void validatePurchaseMoney(int purchaseMoney) {
        if (purchaseMoney % 1000 != 0) {
            throw new IllegalArgumentException(errorPrefix + "로또를 구매할 금액은 1,000으로 나누어 떨어져야 합니다.");
        }
    }

    private static void validateWinningString(String winningString) {
        String regex = "^(\\d+,){5}\\d+$";

        if (!Pattern.matches(regex, winningString)) {
            throw new IllegalArgumentException(errorPrefix + "당첨 번호는 숫자 6개가 ','로 구분되어야 합니다.");
        }

        String[] splitWinningNumbers = winningString.split(",");

        for (String winningNumber : splitWinningNumbers) {
            if (Integer.parseInt(winningNumber) < 1 || Integer.parseInt(winningNumber) > 45) {
                throw new IllegalArgumentException(errorPrefix + "로또 번호는 1부터 45 사이의 숫자여야 합니다.");
            }
        }
    }

    private static void validateBonusWinningNumber(int bonusWinningNumber) {
        if (bonusWinningNumber < 1 || bonusWinningNumber > 45) {
            throw new IllegalArgumentException(errorPrefix + "보너스 숫자는 1부터 45 사이의 숫자여야 합니다.");
        }
    }
}
