package org.poo.commands;

import com.fasterxml.jackson.databind.node.ArrayNode;
import org.poo.bankInput.BankInput;
import org.poo.users.Users;

import java.util.List;

public final class DeleteAccount implements Commands {
    private final Receiver receiver;
    private final List<Users> users;
    private final int timestamp;
    private final String iBAN;
    private final String email;

    public DeleteAccount(final Receiver receiver, final List<Users> users,
                         final String email, final String iBAN, final int timestamp) {
        this.receiver = receiver;
        this.users = users;
        this.iBAN = iBAN;
        this.timestamp = timestamp;
        this.email = email;
    }

    @Override
    public void execute(final BankInput bankInput, final ArrayNode output) {
        receiver.deleteAccount(users, email, iBAN, timestamp, output);
    }

}
