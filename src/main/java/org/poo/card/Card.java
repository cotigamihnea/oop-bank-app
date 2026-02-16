package org.poo.card;

import lombok.Data;
import org.poo.utils.Utils;


@Data
public class Card {
    private String cardNumber;
    private String status;
    private boolean isOneTime = false;
    private boolean isFrozen = false;

    public Card() {
        this.cardNumber = Utils.generateCardNumber();
        this.status = "active";
    }
}
