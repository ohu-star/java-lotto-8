package lotto.controller;

import lotto.util.InputValidator;
import lotto.view.InputView;

public class LottoController {

    public void run() {
        int amount = readValidAmount();
        //TODO: 입력값 검증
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
}
