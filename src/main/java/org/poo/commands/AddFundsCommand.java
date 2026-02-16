package org.poo.commands;

import com.fasterxml.jackson.databind.node.ArrayNode;
import org.poo.bankInput.BankInput;
import org.poo.users.Users;

import java.util.List;

public final class AddFundsCommand implements Commands {
    private final Receiver receiver;
    private final List<Users> users;
    private final int timestamp;
    private final String accountIBAN;
    private final double amount;
    private final String email;

    public AddFundsCommand(final Receiver receiver, final List<Users> users, final String email,
                           final String accountIBAN,
                           final double amount, final int timestamp) {
        this.receiver = receiver;
        this.users = users;
        this.email = email;
        this.timestamp = timestamp;
        this.accountIBAN = accountIBAN;
        this.amount = amount;
    }

    @Override
    public void execute(final BankInput bankInput, final ArrayNode output) {
        receiver.addFunds(users, email, accountIBAN, amount, timestamp);
    }

}
