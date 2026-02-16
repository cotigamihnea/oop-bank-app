package org.poo.commands;

import com.fasterxml.jackson.databind.node.ArrayNode;
import org.poo.bankInput.BankInput;
import org.poo.users.Users;

import java.util.List;

public final class AddAlias implements Commands {
    private final Receiver receiver;
    private final String alias;
    private final String iBAN;
    private final List<Users> users;
    private final String email;
    private final int timestamp;

    public AddAlias(final Receiver receiver, final List<Users> users, final String alias,
                    final String iBAN, final int timestamp, final String email) {
        this.receiver = receiver;
        this.users = users;
        this.alias = alias;
        this.iBAN = iBAN;
        this.email = email;
        this.timestamp = timestamp;
    }

    @Override
    public void execute(final BankInput bankInput, final ArrayNode output) {
        receiver.addAlias(users, email, alias, iBAN, timestamp, output);
    }

}
