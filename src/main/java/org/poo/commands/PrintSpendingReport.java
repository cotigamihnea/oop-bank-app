package org.poo.commands;

import com.fasterxml.jackson.databind.node.ArrayNode;
import org.poo.bankInput.BankInput;
import org.poo.users.Users;

import java.util.List;

public final class PrintSpendingReport implements Commands {

    private final Receiver receiver;
    private final int timestamp;
    private final List<Users> users;
    private final String email;
    private final String account;
    private final int startTimestamp;
    private final int endTimestamp;

    public PrintSpendingReport(final Receiver receiver, final List<Users> users,
                               final int timestamp, final String email,
                               final String account, final int startTimestamp,
                               final int endTimestamp) {
        this.receiver = receiver;
        this.users = users;
        this.timestamp = timestamp;
        this.email = email;
        this.account = account;
        this.startTimestamp = startTimestamp;
        this.endTimestamp = endTimestamp;
    }

    @Override
    public void execute(final BankInput bankInput, final ArrayNode output) {
        receiver.printSpendingReport(users, email, timestamp, startTimestamp, endTimestamp,
                account, output);
    }
}
