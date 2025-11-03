package lotto.validator;

import java.util.Arrays;
import java.util.HashSet;
import java.util.regex.Pattern;

public class UserInputValidator {
    private static final String ERROR_PREFIX = "[ERROR] ";

    public static void validatePurchaseMoney(int purchaseMoney) {
        if (purchaseMoney % 1000 != 0) {
            throw new IllegalArgumentException(ERROR_PREFIX + "로또를 구매할 금액은 1,000으로 나누어 떨어져야 합니다.");
        }
    }

    public static void validateWinningString(String winningString) {
        String regex = "^(\\d+,){5}\\d+$";

        validateWithRegex(winningString, regex);

        String[] splitWinningNumbers = winningString.split(",");
        validateNumberBetween(splitWinningNumbers);
        validateDuplication(splitWinningNumbers);
    }

    private static void validateDuplication(String[] splitWinningNumbers) {
        if (Arrays.asList(splitWinningNumbers).size() != new HashSet<>(Arrays.asList(splitWinningNumbers)).size()) {
            throw new IllegalArgumentException(ERROR_PREFIX + " 당첨 번호는 중복되지 않아야 합니다.");
        }
    }

    private static void validateNumberBetween(String[] splitWinningNumbers) {
        for (String winningNumber : splitWinningNumbers) {
            if (Integer.parseInt(winningNumber) < 1 || Integer.parseInt(winningNumber) > 45) {
                throw new IllegalArgumentException(ERROR_PREFIX + "로또 번호는 1부터 45 사이의 숫자여야 합니다.");
            }
        }
    }

    private static void validateWithRegex(String winningString, String regex) {
        if (!Pattern.matches(regex, winningString)) {
            throw new IllegalArgumentException(ERROR_PREFIX + "당첨 번호는 숫자 6개가 ','로 구분되어야 합니다.");
        }
    }

    public static void validateBonusWinningNumber(int bonusWinningNumber) {
        if (bonusWinningNumber < 1 || bonusWinningNumber > 45) {
            throw new IllegalArgumentException(ERROR_PREFIX + "보너스 숫자는 1부터 45 사이의 숫자여야 합니다.");
        }
    }
}
