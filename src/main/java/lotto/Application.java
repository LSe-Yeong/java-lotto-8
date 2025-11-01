package lotto;

import camp.nextstep.edu.missionutils.Console;
import lotto.validator.UserInputValidator;

public class Application {
    public static void main(String[] args) {
        int purchaseMoney = Integer.parseInt(Console.readLine());
        String winningString = Console.readLine();
        int bonusWinningNumber = Integer.parseInt(Console.readLine());

        UserInputValidator.validateUserInput(purchaseMoney, winningString, bonusWinningNumber);
    }
}
