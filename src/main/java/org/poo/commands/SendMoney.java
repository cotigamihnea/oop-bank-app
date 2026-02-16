package org.poo.commands;

import com.fasterxml.jackson.databind.node.ArrayNode;
import org.poo.bankInput.BankInput;
import org.poo.exchangeRates.ExchangeRates;
import org.poo.users.Users;

import java.util.List;

public final class SendMoney implements Commands {

    private final Receiver receiver;
    private final List<ExchangeRates> exchangeRates;
    private final List<Users> users;
    private final String email;
    private final String senderIBAN;
    private final String receiverIBAN;
    private final double amount;
    private final String currency;
    private final String description;
    private final int timestamp;

    public SendMoney(final Receiver receiver, final List<ExchangeRates> exchangeRates,
                     final List<Users> users, final String email, final String senderIBAN,
                     final String receiverIBAN, final double amount, final String currency,
                     final String description, final int timestamp) {
        this.receiver = receiver;
        this.exchangeRates = exchangeRates;
        this.users = users;
        this.email = email;
        this.senderIBAN = senderIBAN;
        this.receiverIBAN = receiverIBAN;
        this.amount = amount;
        this.currency = currency;
        this.description = description;
        this.timestamp = timestamp;
    }

    @Override
    public void execute(final BankInput input, final ArrayNode output) {
        // Implementation of sending money
        receiver.sendMoney(users, exchangeRates, email, senderIBAN,
                receiverIBAN, amount, currency, description, timestamp, output);
    }

}
