package org.poo.account;

// ctrl+alt+l
// ctrl+alt+o

import lombok.Data;
import lombok.NoArgsConstructor;
import org.poo.business.Business;
import org.poo.card.Card;
import org.poo.commerciants.Commerciants;
import org.poo.fileio.CommandInput;
import org.poo.transactions.Transactions;
import org.poo.utils.Utils;
import java.util.ArrayList;


@Data
@NoArgsConstructor
public class Account {

    private String iBAN;
    private double balance;
    private String currency;
    private String accountType;
    private int timestamp;
    private double interestRate;
    private double minimumBalance = 0;
    private ArrayList<Card> cards = new ArrayList<Card>();
    private boolean hasInterestChanges = false;
    private String accountPlan;
    private ArrayList<Transactions> acctransactions = new ArrayList<Transactions>();
    private ArrayList<Transactions> spentTransactions = new ArrayList<Transactions>();
    private ArrayList<Commerciants> commerciants = new ArrayList<Commerciants>();
    private int nrOfTransactionsNR = 0;
    private boolean hasUsedFoodCashback = false;
    private boolean hasUsedClothesCashback = false;
    private boolean hasUsedTechCashback = false;
    private double cashbackThresholdSpent = 0;

    private Business business;

    public Account(final CommandInput commandInput) {
        this.iBAN = Utils.generateIBAN();
        this.balance = 0.0;
        this.currency = commandInput.getCurrency();
        this.accountType = commandInput.getAccountType();
        this.timestamp = commandInput.getTimestamp();
        if (this.accountType.equals("savings")) {
            this.interestRate = commandInput.getInterestRate();
        }
        if (this.accountType.equals("business")) {
            this.business = new Business();
        }
    }

    public Account(final String currency, final String accountType, final int timestamp,
                   final double interestRate) {
        this.iBAN = Utils.generateIBAN();
        this.balance = 0.0;
        this.currency = currency;
        this.accountType = accountType;
        this.timestamp = timestamp;
        if (this.accountType.equals("savings")) {
            this.interestRate = interestRate;
        }
        if (this.accountType.equals("business")) {
            this.business = new Business();
        }
    }
}
