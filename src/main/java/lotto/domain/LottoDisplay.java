package lotto.domain;

import java.util.List;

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

        sb.toString();
    }

    private static String formatNumber(List<Integer> numbers, int idx) {
        if (idx == numbers.size() - 1) {
            return String.valueOf(numbers.get(idx));
        }

        return String.valueOf(numbers.get(idx)) + ", ";
    }
}
