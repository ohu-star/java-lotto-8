package lotto.view;

import lotto.Lotto;
import java.util.List;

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
}