package org.poo.commands;

import com.fasterxml.jackson.databind.node.ArrayNode;
import org.poo.bankInput.BankInput;
import org.poo.users.Users;

import java.util.List;


public final class DeleteCard implements Commands {
    private final Receiver receiver;
    private final String cardNumber;
    private final int timestamp;
    private final List<Users> users;
    private final String email;

    public DeleteCard(final Receiver receiver, final List<Users> users,
                      final String email, final String cardNumber,
                      final int timestamp) {
        this.receiver = receiver;
        this.users = users;
        this.cardNumber = cardNumber;
        this.timestamp = timestamp;
        this.email = email;
    }

    @Override
    public void execute(final BankInput bankInput, final ArrayNode output) {
        receiver.deleteCard(users, email, cardNumber, timestamp, output);
    }

}
