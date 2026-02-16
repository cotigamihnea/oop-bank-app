package org.poo.commands;

import com.fasterxml.jackson.databind.node.ArrayNode;
import org.poo.bankInput.BankInput;
import org.poo.users.Users;

import java.util.List;

public final class PrintUsersCommand implements Commands {
    private final Receiver receiver;
    private final List<Users> users;
    private final int timestamp;

    public PrintUsersCommand(final Receiver receiver, final List<Users> users,
                             final int timestamp) {
        this.receiver = receiver;
        this.users = users;
        this.timestamp = timestamp;
    }

    @Override
    public void execute(final BankInput bankInput, final ArrayNode output) {
        receiver.printUsers(users, output, timestamp);
    }
}
