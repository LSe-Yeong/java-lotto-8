package lotto.util;

import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.WinningLotto;

public class LottoUtil {
    public static double calculateRateOfReturn(List<Lotto> lottos, WinningLotto winningLotto) {
        int sumOfReturn = 0;

        for (Lotto lotto : lottos) {
            int rank = lotto.calculateRank(winningLotto);
            sumOfReturn += lotto.calculateReturn(rank);
        }

        return Math.round((sumOfReturn / lottos.size()) * 10) / 100.0;
    }
}
