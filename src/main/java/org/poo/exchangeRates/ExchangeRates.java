package org.poo.exchangeRates;

import lombok.Data;
import org.poo.fileio.ExchangeInput;

@Data

public class ExchangeRates {
    private final String from;
    private final String to;
    private final double rate;

    public ExchangeRates(final ExchangeInput exchangeInput) {
        this.from = exchangeInput.getFrom();
        this.to = exchangeInput.getTo();
        this.rate = exchangeInput.getRate();
    }

    public ExchangeRates(final String from, final String to, final double rate) {
        this.from = from;
        this.to = to;
        this.rate = rate;
    }
}
