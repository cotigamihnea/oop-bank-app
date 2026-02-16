package org.poo.commerciants;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.poo.fileio.CommerciantInput;

@Data
@NoArgsConstructor
public final class Commerciants {
    private String name;
    private int id;
    private String account;
    private String type;
    private String cashbackStrategy;
    private double amountSpent;
    private int timestamp;
    private double totalSpentForPrinting;

    public Commerciants(final CommerciantInput commerciantInput) {
        this.name = commerciantInput.getCommerciant();
        this.id = commerciantInput.getId();
        this.account = commerciantInput.getAccount();
        this.type = commerciantInput.getType();
        this.cashbackStrategy = commerciantInput.getCashbackStrategy();
    }

    public Commerciants(final String name, final double amountSpent, final int timestamp) {
        this.name = name;
        this.amountSpent = amountSpent;
        this.timestamp = timestamp;
    }
}
