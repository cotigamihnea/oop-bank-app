package org.poo.commands;

import com.fasterxml.jackson.databind.node.ArrayNode;
import org.poo.bankInput.BankInput;
import org.poo.users.Users;
import java.util.List;

public final class AddNewBusinessAssociate implements Commands {

    private Receiver receiver;
    private List<Users> users;
    private String role;
    private String email;
    private String iBAN;
    private int timestamp;


    public AddNewBusinessAssociate(final Receiver receiver, final String iBAN,
                                   final String role,
                                   final String email, final int timestamp,
                                   final List<Users> users) {
        this.receiver = receiver;
        this.iBAN = iBAN;
        this.role = role;
        this.email = email;
        this.timestamp = timestamp;
        this.users = users;
    }

    @Override
    public void execute(final BankInput bankInput, final ArrayNode output) {
        receiver.addNewBusinessAssociate(email, timestamp, users, output, iBAN, role);
    }
}
