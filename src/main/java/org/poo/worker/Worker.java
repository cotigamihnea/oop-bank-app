package org.poo.worker;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.poo.account.Account;
import org.poo.business.Business;
import org.poo.transactions.Transactions;

import java.util.ArrayList;

@Data
@NoArgsConstructor
public class Worker {
    private Business job;
    private Account account;
    private String type;
    private double spent;
    private double deposited;
    private ArrayList<Transactions> jobTransactions = new ArrayList<>();

    public Worker(final Business job, final String type) {
        this.job = job;
        this.type = type;
        this.spent = 0;
        this.deposited = 0;
    }
}
