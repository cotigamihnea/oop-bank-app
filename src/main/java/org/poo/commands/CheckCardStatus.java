package org.poo.commands;

import com.fasterxml.jackson.databind.node.ArrayNode;
import org.poo.bankInput.BankInput;
import org.poo.users.Users;

import java.util.List;

public final class CheckCardStatus implements Commands {
    private final Receiver receiver;
    private final String cardNumber;
    private final String email;
    private final List<Users> users;
    private final int timestamp;

    public CheckCardStatus(final Receiver receiver, final String cardNumber,
                           final String email, final List<Users> users, final int timestamp) {
        this.receiver = receiver;
        this.cardNumber = cardNumber;
        this.email = email;
        this.users = users;
        this.timestamp = timestamp;
    }

    @Override
    public void execute(final BankInput bankInput, final ArrayNode output) {
        receiver.checkCardStatus(cardNumber, email, output, users, timestamp);
    }

}
