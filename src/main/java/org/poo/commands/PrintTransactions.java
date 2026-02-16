package org.poo.commands;

import com.fasterxml.jackson.databind.node.ArrayNode;
import org.poo.bankInput.BankInput;
import org.poo.users.Users;

import java.util.List;


public final class PrintTransactions implements Commands {

    private final Receiver receiver;
    private final int timestamp;
    private final List<Users> users;
    private final String email;

    public PrintTransactions(final Receiver receiver, final List<Users> users,
                             final int timestamp, final String email) {
        this.receiver = receiver;
        this.users = users;
        this.timestamp = timestamp;
        this.email = email;
    }

    @Override
    public void execute(final BankInput bankInput, final ArrayNode output) {
        receiver.printTransactions(users, email, timestamp, output);
    }
}
