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
        int purchaseMoney = Integer.parseInt(Console.readLine());
        List<Lotto> purchasedLottos = new ArrayList<>();

        int countOfLotto = purchaseMoney / 1000;
        for (int i = 0; i < countOfLotto; i++) {
            purchasedLottos.add(LottoPublisher.publish());
        }
        LottoDisplay.displayLottosNumbers(purchasedLottos);

        String winningString = Console.readLine();
        int bonusWinningNumber = Integer.parseInt(Console.readLine());

        UserInputValidator.validateUserInput(purchaseMoney, winningString, bonusWinningNumber);

        List<Integer> winningNumbers = Arrays.stream(winningString.split(","))
                .map(Integer::parseInt)
                .collect(Collectors.toList());


        WinningLotto winningLotto = new WinningLotto(winningNumbers, bonusWinningNumber);

        LottoDisplay.displayLottoStatistics(purchasedLottos, winningLotto);

    }
}
