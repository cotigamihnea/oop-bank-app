package org.poo.commands;

import com.fasterxml.jackson.databind.node.ArrayNode;
import org.poo.bankInput.BankInput;
import org.poo.exchangeRates.ExchangeRates;
import org.poo.splitPaymentDetails.SplitPaymentDetails;
import org.poo.users.Users;

import java.util.List;

public final class AcceptSplitPayment implements Commands {

    private final Receiver receiver;
    private final String email;
    private final List<Users> users;
    private final int timestamp;
    private final List<ExchangeRates> exchangeRates;
    private final List<List<SplitPaymentDetails>> splitPayments;
    private final String type;

    public AcceptSplitPayment(final Receiver receiver,
                              final String email, final int timestamp,
                              final List<ExchangeRates> exchangeRates,
                              final List<List<SplitPaymentDetails>> splitPayments,
                              final List<Users> users,
                              final String type) {
        this.receiver = receiver;
        this.email = email;
        this.timestamp = timestamp;
        this.users = users;
        this.exchangeRates = exchangeRates;
        this.splitPayments = splitPayments;
        this.type = type;
    }

    @Override
    public void execute(final BankInput bankInput, final ArrayNode commands) {
        receiver.acceptSplitPayment(splitPayments, email, timestamp, users,
                exchangeRates, type);
    }
}
