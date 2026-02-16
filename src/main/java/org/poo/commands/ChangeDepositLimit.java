package org.poo.commands;

import com.fasterxml.jackson.databind.node.ArrayNode;
import org.poo.bankInput.BankInput;
import org.poo.users.Users;

import java.util.List;

public final class ChangeDepositLimit implements Commands {

    private Receiver receiver;
    private String iBAN;
    private double limit;
    private String email;
    private int timestamp;
    private List<Users> users;

    public ChangeDepositLimit(final Receiver receiver, final List<Users> users,
                              final String email, final String iBAN,
                              final double limit, final int timestamp) {
        this.receiver = receiver;
        this.iBAN = iBAN;
        this.limit = limit;
        this.timestamp = timestamp;
        this.users = users;
        this.email = email;
    }

    @Override
    public void execute(final BankInput bankInput, final ArrayNode output) {
        receiver.changeDepositLimit(email, timestamp, users, output, iBAN, limit);
    }
}
