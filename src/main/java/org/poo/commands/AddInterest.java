package org.poo.commands;

import com.fasterxml.jackson.databind.node.ArrayNode;
import org.poo.bankInput.BankInput;
import org.poo.users.Users;

import java.util.List;

public final class AddInterest implements Commands {

    private final Receiver receiver;
    private final String accountIBAN;
    private final int timestamp;
    private final List<Users> users;

    public AddInterest(final Receiver receiver, final String account,
                       final int timestamp, final List<Users> users) {
        this.receiver = receiver;
        this.accountIBAN = account;
        this.timestamp = timestamp;
        this.users = users;
    }

    @Override
    public void execute(final BankInput bankInput, final ArrayNode output) {
        receiver.addInterest(accountIBAN, timestamp, users, output);
    }

}
