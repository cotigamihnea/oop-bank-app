package org.poo.commands;

import com.fasterxml.jackson.databind.node.ArrayNode;
import org.poo.bankInput.BankInput;
import org.poo.commerciants.Commerciants;
import org.poo.exchangeRates.ExchangeRates;
import org.poo.users.Users;

import java.util.List;


public final class PayOnline implements Commands {
    private final Receiver receiver;
    private final String cardNumber;
    private final double amount;
    private final String currency;
    private final int timestamp;
    private final String email;
    private final String description;
    private final String merchant;
    private final List<Users> users;
    private final List<ExchangeRates> exchangeRates;
    private final List<Commerciants> commerciants;

    public PayOnline(final Receiver receiver, final String cardNumber,
                     final double amount,
                     final String currency, final int timestamp, final String email,
                     final String description, final String merchant,
                     final List<Users> users,
                     final List<ExchangeRates> exchangeRates,
                     final List<Commerciants> commerciants) {
        this.receiver = receiver;
        this.cardNumber = cardNumber;
        this.amount = amount;
        this.currency = currency;
        this.timestamp = timestamp;
        this.email = email;
        this.description = description;
        this.merchant = merchant;
        this.users = users;
        this.exchangeRates = exchangeRates;
        this.commerciants = commerciants;
    }

    @Override
    public void execute(final BankInput bankInput, final ArrayNode output) {
        receiver.payOnline(cardNumber, amount, currency, timestamp,
                email, description, merchant, users, exchangeRates,
                commerciants, output);
    }

}
