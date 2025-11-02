package lotto.domain;

import java.util.List;
import lotto.util.LottoUtil;

public class LottoDisplay {
    public static void displayLottosNumbers(List<Lotto> lottos) {
        StringBuilder sb = new StringBuilder();
        sb.append(String.valueOf(lottos.size()) + "개를 구매했습니다.\n");

        for (Lotto lotto : lottos) {
            sb.append("[");
            for (int i = 0; i < lotto.getNumbers().size(); i++) {
                sb.append(formatNumber(lotto.getNumbers(), i));
            }
            sb.append("]\n");
        }

        System.out.println(sb.toString());
    }

    private static String formatNumber(List<Integer> numbers, int idx) {
        if (idx == numbers.size() - 1) {
            return String.valueOf(numbers.get(idx));
        }

        return String.valueOf(numbers.get(idx)) + ", ";
    }

    public static void displayLottoStatistics(List<Lotto> lottos, WinningLotto winningLotto) {
        StringBuilder sb = new StringBuilder();
        int[] rankCounts = new int[6];

        for (Lotto lotto : lottos) {
            rankCounts[lotto.calculateRank(winningLotto) - 1] += 1;
        }

        sb.append("당첨 통계\n---\n");

        for (int rank = 5; rank >= 1; rank--) {
            LottoRank lottoRank = LottoRank.getLottoRankByRank(rank);
            sb.append(lottoRank.getNormalWinningCount() + "개 일치");
            if (lottoRank.getBonusWinningCount() == 1) {
                sb.append(", 보너스 볼 일치");
            }
            sb.append(" (" + formatWinningMoney(lottoRank.getWinningMoney()) + "원)");
            sb.append(" - ");
            sb.append(rankCounts[rank - 1] + "개\n");
        }

        sb.append("총 수익률은 " + LottoUtil.calculateRateOfReturn(lottos, winningLotto) + "%입니다.");

        System.out.println(sb.toString());
    }

    private static String formatWinningMoney(int winningMoney) {
        return String.format("%,d", winningMoney);
    }

}
