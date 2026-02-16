package org.poo.commands;

import org.poo.exchangeRates.ExchangeRates;
import org.poo.users.Users;
import org.poo.bankInput.BankInput;
import com.fasterxml.jackson.databind.node.ArrayNode;

import java.util.List;

public final class UpgradePlan implements Commands {

    private final Receiver receiver;
    private final int timestamp;
    private final String account;
    private final List<Users> users;
    private final String newPlanType;
    private final List<ExchangeRates> exchangeRates;

    public UpgradePlan(final Receiver receiver, final int timestamp,
                       final List<Users> users, final String account, final String newPlanType,
                       final List<ExchangeRates> exchangeRates) {
        this.receiver = receiver;
        this.timestamp = timestamp;
        this.users = users;
        this.account = account;
        this.newPlanType = newPlanType;
        this.exchangeRates = exchangeRates;
    }

    @Override
    public void execute(final BankInput bankInput, final ArrayNode output) {
        receiver.upgradePlan(account, timestamp, users, newPlanType, output, exchangeRates);
    }
}
