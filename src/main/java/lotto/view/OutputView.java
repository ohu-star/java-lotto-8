package lotto.view;

import lotto.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.Rank;

import java.util.List;
import java.util.Map;

public class OutputView {

    private OutputView() {
    }

    public static void printPurchaseCount(int count) {
        System.out.printf("\n%d개를 구매했습니다.%n", count);
    }

    public static void printLottos(List<Lotto> lottos) {
        for (Lotto lotto : lottos) {
            System.out.println(lotto);
        }
    }

    public static void printStatistics(LottoResult lottoResult) {
        System.out.println("당첨 통계");
        System.out.println("---");
        for (Map.Entry<Rank, Integer> entry : lottoResult.getResult().entrySet()) {
            if (entry.getKey() == Rank.NONE) continue;
            System.out.printf("%d개 일치%s (%s원) - %d개%n",
                    entry.getKey().ordinal() == 1 ? 5 : entry.getKey().ordinal() + 3,
                    entry.getKey() == Rank.SECOND ? ", 보너스 볼 일치" : "",
                    String.format("%,d", entry.getKey().getPrize()),
                    entry.getValue());
        }
    }
}