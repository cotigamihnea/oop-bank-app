package org.poo.commands;

import org.poo.users.Users;
import org.poo.bankInput.BankInput;
import com.fasterxml.jackson.databind.node.ArrayNode;

import java.util.List;


public final class WithdrawSavings implements Commands {

    private final Receiver receiver;
    private final int timestamp;
    private final String account;
    private final List<Users> users;
    private final double amount;


    public WithdrawSavings(final Receiver receiver, final int timestamp,
                           final List<Users> users, final String account,
                           final double amount) {
    this.receiver = receiver;
    this.timestamp = timestamp;
    this.users = users;
    this.account = account;
    this.amount = amount;
}

    @Override
    public void execute(final BankInput bankInput, final ArrayNode output) {
        receiver.withdrawSavings(account, timestamp, users, output, amount);
    }
}
