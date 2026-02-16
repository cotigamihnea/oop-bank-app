package org.poo.commands;

import com.fasterxml.jackson.databind.node.ArrayNode;
import org.poo.bankInput.BankInput;
import org.poo.exchangeRates.ExchangeRates;
import org.poo.users.Users;

import java.util.List;

public final class AddAccountCommand implements Commands {
    private final Receiver receiver;
    private final List<Users> users;
    private final int timestamp;
    private final String accountType;
    private final String currency;
    private final String email;
    private final double interestRate;
    private final List<ExchangeRates> exchangeRates;


    public AddAccountCommand(final Receiver receiver, final List<Users> users,
                             final String email,
                             final String currency, final String accountType,
                             final int timestamp, final double interestRate,
                             final List<ExchangeRates> exchangeRates) {
        this.receiver = receiver;
        this.email = email;
        this.users = users;
        this.currency = currency;
        this.accountType = accountType;
        this.timestamp = timestamp;
        this.interestRate = interestRate;
        this.exchangeRates = exchangeRates;
    }

    @Override
    public void execute(final BankInput bankInput, final ArrayNode output) {
        receiver.addAccount(users, email, currency, accountType, timestamp,
                interestRate, exchangeRates);
    }

}
