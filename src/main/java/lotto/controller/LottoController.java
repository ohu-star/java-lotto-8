package lotto.controller;

import lotto.Lotto;
import lotto.util.InputValidator;
import lotto.view.InputView;

import java.util.ArrayList;
import java.util.List;

public class LottoController {

    public void run() {
        int amount = readValidAmount();
        int count = amount / 1000;

        List<Lotto> lottos = createLottos(count);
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

    public List<Lotto> createLottos(int count) {
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            lottos.add(Lotto.createRandomLotto());
        }
        return lottos;
    }
}
