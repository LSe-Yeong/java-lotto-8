package lotto;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import lotto.domain.Lotto;
import lotto.domain.LottoDisplay;
import lotto.domain.LottoPublisher;
import lotto.domain.WinningLotto;
import lotto.validator.UserInputValidator;

public class Application {
    public static void main(String[] args) {
        int purchaseMoney;
        String winningString;
        int bonusWinningNumber;
        WinningLotto winningLotto;

        while (true) {
            try {
                System.out.println("구입금액을 입력해 주세요.");
                purchaseMoney = Integer.parseInt(Console.readLine());
                UserInputValidator.validatePurchaseMoney(purchaseMoney);
                break;
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] 로또 구입 금액은 숫자만 입력 가능합니다.");
            } catch (IllegalArgumentException e) {
                System.out.println("[ERROR] 로또를 구매할 금액은 1,000으로 나누어 떨어져야 합니다.");
            }
        }

        List<Lotto> purchasedLottos = new ArrayList<>();

        int countOfLotto = purchaseMoney / 1000;
        for (int i = 0; i < countOfLotto; i++) {
            purchasedLottos.add(LottoPublisher.publish());
        }
        LottoDisplay.displayLottosNumbers(purchasedLottos);

        while (true) {
            try {
                System.out.println("당첨 번호를 입력해 주세요.");
                winningString = Console.readLine();
                UserInputValidator.validateWinningString(winningString);
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        while (true) {
            try {
                System.out.println("보너스 번호를 입력해 주세요.");
                bonusWinningNumber = Integer.parseInt(Console.readLine());
                UserInputValidator.validateBonusWinningNumber(bonusWinningNumber);
                List<Integer> winningNumbers = Arrays.stream(winningString.split(","))
                        .map(Integer::parseInt)
                        .collect(Collectors.toList());
                winningLotto = new WinningLotto(winningNumbers, bonusWinningNumber);
                break;
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] 보너스 번호는 숫자만 입력 가능합니다.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        LottoDisplay.displayLottoStatistics(purchasedLottos, winningLotto);

    }
}
