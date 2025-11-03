package lotto.controller;

import lotto.Lotto;
import lotto.util.InputValidator;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.ArrayList;
import java.util.List;

public class LottoController {

    public void run() {
        int amount = readValidAmount();
        int count = amount / 1000;

        List<Lotto> lottos = createLottos(count);

        OutputView.printPurchaseCount(count);
        OutputView.printLottos(lottos);

        Lotto winningLotto = readWinningLotto();
        System.out.println(winningLotto);
    }

    public int readValidAmount() {
        try {
            int amount = InputView.readAmount();
            InputValidator.validateInputAmount(amount);
            return amount;
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        return 0;
    }

    private Lotto readWinningLotto() {
            try {
                List<Integer> numbers = InputView.readWinningNumbers();
                InputValidator.validateWinningNumbers(numbers);
                return new Lotto(numbers);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        return null;
    }

    public List<Lotto> createLottos(int count) {
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            lottos.add(Lotto.createRandomLotto());
        }
        return lottos;
    }
}
