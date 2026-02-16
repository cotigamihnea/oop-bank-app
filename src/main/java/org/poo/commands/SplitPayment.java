package org.poo.commands;

import com.fasterxml.jackson.databind.node.ArrayNode;
import org.poo.bankInput.BankInput;
import org.poo.exchangeRates.ExchangeRates;
import org.poo.splitPaymentDetails.SplitPaymentDetails;
import org.poo.users.Users;

import java.util.List;


public final class SplitPayment implements Commands {
    private final Receiver receiver;
    private final double totalAmount;
    private final String currency;
    private final String description;
    private final List<String> iBANs;
    private final int timestamp;
    private final List<ExchangeRates> exchangeRates;
    private final List<Users> users;
    private final String type;
    private final List<Double> amounts;
    private final List<List<SplitPaymentDetails>> splitPayments;

    public SplitPayment(final Receiver receiver, final List<ExchangeRates> exchangeRates,
                        final List<Users> users, final double totalAmount,
                        final String currency, final String description,
                        final List<String> iBANs, final int timestamp,
                        final String type, final List<Double> amounts,
                        final List<List<SplitPaymentDetails>> splitPayments) {
        this.receiver = receiver;
        this.totalAmount = totalAmount;
        this.currency = currency;
        this.description = description;
        this.iBANs = iBANs;
        this.timestamp = timestamp;
        this.exchangeRates = exchangeRates;
        this.users = users;
        this.type = type;
        if (type.equals("custom")) {
            this.amounts = amounts;
        } else {
            this.amounts = null;
        }
        this.splitPayments = splitPayments;
    }

    @Override
    public void execute(final BankInput bankInput, final ArrayNode commands) {
        if (type.equals("custom")) {
            receiver.createCustomSplitPayment(currency, iBANs, users,
                    amounts, splitPayments, timestamp, type);
        } else {
            receiver.createEqualSplitPayment(currency, iBANs, users,
                    totalAmount, splitPayments, timestamp, type);
        }
    }
}
