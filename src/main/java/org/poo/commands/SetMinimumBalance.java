package org.poo.commands;

import com.fasterxml.jackson.databind.node.ArrayNode;
import org.poo.bankInput.BankInput;
import org.poo.users.Users;

import java.util.List;


public final class SetMinimumBalance implements Commands {
    private final Receiver receiver;
    private final double minimumBalance;
    private final String email;
    private final int timestamp;
    private final List<Users> users;
    private final String iBAN;

    public SetMinimumBalance(final Receiver receiver, final double minimumBalance,
                             final String email, final int timestamp,
                             final List<Users> users, final String iBAN) {
        this.receiver = receiver;
        this.minimumBalance = minimumBalance;
        this.email = email;
        this.timestamp = timestamp;
        this.users = users;
        this.iBAN = iBAN;
    }

    @Override
    public void execute(final BankInput bankInput, final ArrayNode output) {
        receiver.setMinimumBalance(minimumBalance, email, iBAN, timestamp, users);
    }
}
