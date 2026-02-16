package org.poo.commands;

import com.fasterxml.jackson.databind.node.ArrayNode;
import org.poo.bankInput.BankInput;
import org.poo.users.Users;

import java.util.List;

public final class BusinessReport implements Commands {
    private Receiver receiver;
    private String type;
    private int startTimestamp;
    private int endTimestamp;
    private String iBAN;
    private int timestamp;
    private List<Users> users;

    public BusinessReport(final Receiver receiver, final String type,
                          final int startTimestamp,
                          final int endTimestamp, final String iBAN,
                          final int timestamp, final List<Users> users) {
        this.receiver = receiver;
        this.type = type;
        this.startTimestamp = startTimestamp;
        this.endTimestamp = endTimestamp;
        this.iBAN = iBAN;
        this.timestamp = timestamp;
        this.users = users;
    }

    @Override
    public void execute(final BankInput bankInput, final ArrayNode output) {
        receiver.businessReport(users, timestamp, startTimestamp,
                endTimestamp, iBAN, type, output);
    }
}
