package org.poo.splitPaymentDetails;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor

public final class SplitPaymentDetails {
    private double allAmount;
    private String iBAN;
    private double amount;
    private String email;
    private int timestamp;
    private boolean didAccept = false;
    private String currency;
    private String type;

    public boolean getDidAccept() {
        return didAccept;
    }
}
