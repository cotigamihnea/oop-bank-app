package org.poo.commands;

import com.fasterxml.jackson.databind.node.ArrayNode;
import org.poo.bankInput.BankInput;
import org.poo.users.Users;

import java.util.List;


public final class AddCardCommand implements Commands {
    private final Receiver receiver;
    private final List<Users> users;
    private final int timestamp;
    private final String accountIBAN;
    private final String email;
    private final boolean isOnetime;

    public AddCardCommand(final Receiver receiver, final List<Users> users, final String email,
                          final String account, final int timestamp, final boolean isOnetime) {
        this.receiver = receiver;
        this.users = users;
        this.email = email;
        this.accountIBAN = account;
        this.timestamp = timestamp;
        this.isOnetime = isOnetime;
    }

    @Override
    public void execute(final BankInput bankInput, final ArrayNode output) {
        receiver.addCard(users, email, accountIBAN, timestamp, isOnetime);
    }

}
