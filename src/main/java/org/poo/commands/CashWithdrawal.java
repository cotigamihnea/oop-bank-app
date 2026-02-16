package org.poo.commands;

import com.fasterxml.jackson.databind.node.ArrayNode;
import org.poo.bankInput.BankInput;
import org.poo.exchangeRates.ExchangeRates;
import org.poo.users.Users;

import java.util.List;

public final class CashWithdrawal implements Commands {

    private final Receiver receiver;
    private final int timestamp;
    private final String email;
    private final List<Users> users;
    private final double amount;
    private final String card;
    private final List<ExchangeRates> exchangeRates;


    public CashWithdrawal(final Receiver receiver, final int timestamp,
                          final List<Users> users, final String email,
                          final double amount, final String card,
                          final List<ExchangeRates> exchangeRates) {
        this.receiver = receiver;
        this.timestamp = timestamp;
        this.users = users;
        this.email = email;
        this.amount = amount;
        this.card = card;
        this.exchangeRates = exchangeRates;
    }

    @Override
    public void execute(final BankInput bankInput, final ArrayNode output) {
        receiver.cashWithdrawal(email, timestamp, users, output,
                amount, card, exchangeRates);
    }
}
