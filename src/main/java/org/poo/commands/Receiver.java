package org.poo.commands;

import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.poo.account.Account;
import org.poo.alias.Alias;
import org.poo.card.Card;
import org.poo.commerciants.Commerciants;
import org.poo.exchangeRates.ExchangeRates;
import org.poo.splitPaymentDetails.SplitPaymentDetails;
import org.poo.transactions.Transactions;
import org.poo.users.Users;
import org.poo.worker.Worker;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public final class Receiver {

    private final int warningAmount = 30;

    /**
     * This method prints the users.
     *
     * @param users     the list of users
     * @param output    the output array
     * @param timestamp the timestamp of the command
     */
    public void printUsers(final List<Users> users, final ArrayNode output, final int timestamp) {
        ObjectNode commandNode = output.objectNode();
        commandNode.put("command", "printUsers");
        ArrayNode outputArray = commandNode.putArray("output");

        for (Users user : users) {
            ObjectNode userNode = output.objectNode();
            userNode.put("firstName", user.getFirstName());
            userNode.put("lastName", user.getLastName());
            userNode.put("email", user.getEmail());

            ArrayNode accountsNode = userNode.putArray("accounts");
            for (Account account : user.getAccounts()) {
                ObjectNode accountNode = accountsNode.addObject();
                accountNode.put("IBAN", account.getIBAN());
                accountNode.put("balance", account.getBalance());
                accountNode.put("currency", account.getCurrency());
                accountNode.put("type", account.getAccountType());
                ArrayNode cardsNode = accountNode.putArray("cards");
                for (Card card : account.getCards()) {
                    ObjectNode cardNode = cardsNode.addObject();
                    cardNode.put("cardNumber", card.getCardNumber());
                    cardNode.put("status", card.getStatus());
                }
            }
            outputArray.add(userNode);
        }
        commandNode.put("timestamp", timestamp);
        output.add(commandNode);
    }

    /**
     * This method prints the transactions of a user.
     *
     * @param users     the list of users
     * @param email     the email of the user
     * @param timestamp the timestamp of the command
     * @param output    the output array
     */
    public void printTransactions(final List<Users> users, final String email,
                                  final int timestamp, final ArrayNode output) {
        for (Users user : users) {
            if (user.getEmail().equals(email)) {
                user.getTransactions().sort(Comparator.comparing(Transactions::getTimestamp));
                ObjectNode commandNode = output.objectNode();
                commandNode.put("command", "printTransactions");
                ArrayNode outputArray = commandNode.putArray("output");
                for (Transactions transaction : user.getTransactions()) {
                    ObjectNode transactionNode = output.objectNode();
                    if (transaction.getNewPlanType() != null) {
                        transactionNode.put("newPlanType", transaction.getNewPlanType());
                        transactionNode.put("accountIBAN", transaction.getAccount());
                    }
                    if (transaction.getAmount() != 0) {
                        transactionNode.put("amount",
                                transaction.getAmount() + " " + transaction.getCurrency());
                    }
                    if (transaction.getAmountPayed() != 0) {
                        transactionNode.put("amount", transaction.getAmountPayed());
                    }
                    transactionNode.put("timestamp", transaction.getTimestamp());
                    transactionNode.put("description", transaction.getDescription());
                    if (transaction.getCommand() != null) {
                        transactionNode.put("command", transaction.getCommand());
                    }
                    if (transaction.getTransferType() != null) {
                        transactionNode.put("transferType", transaction.getTransferType());
                    }
                    if (transaction.getRecieverIBAN() != null) {
                        transactionNode.put("receiverIBAN", transaction.getRecieverIBAN());
                    }
                    if (transaction.getSenderIBAN() != null) {
                        transactionNode.put("senderIBAN", transaction.getSenderIBAN());
                    }
                    if (transaction.getType() != null) {
                        transactionNode.put("type", transaction.getType());
                    }
                    if (transaction.getCommerciant() != null) {
                        transactionNode.put("commerciant", transaction.getCommerciant());
                    }
                    if (transaction.getCardHodler() != null) {
                        transactionNode.put("cardHolder", transaction.getCardHodler());
                    }
                    if (transaction.getCardNumber() != null) {
                        transactionNode.put("card", transaction.getCardNumber());
                    }
                    if (transaction.getAccount() != null && transaction.getNewPlanType() == null) {
                        transactionNode.put("account", transaction.getAccount());
                    }
                    if (transaction.getIBANs() != null) {
                        if (transaction.getError() != null) {
                            transactionNode.put("error", "Account "
                                    + transaction.getError()
                                    + " has insufficient funds for a split payment.");
                        }
                        if (transaction.getCurrency() != null) {
                            transactionNode.put("currency", transaction.getCurrency());
                        }
                        ArrayNode involvedAccountsNode =
                                transactionNode.putArray("involvedAccounts");
                        for (String iBAN : transaction.getIBANs()) {
                            involvedAccountsNode.add(iBAN);
                        }
                    }
                    if (transaction.getSplitDescription() != null) {
                        transactionNode.put("description",
                                String.format("%s %.2f %s", transaction.getSplitDescription(),
                                        transaction.getAmountPayedSplit()
                                                * transaction.getIBANs().size(),
                                        transaction.getCurrency()));
                    }
                    if (transaction.getInterestReceived() != 0) {
                        transactionNode.put("amount", transaction.getInterestReceived());
                        transactionNode.put("currency", transaction.getCurrency());
                    }
                    if (transaction.getAmountForUsers() != null) {
                        ArrayNode amountForUsersNode = transactionNode.putArray("amountForUsers");
                        for (Double amountForUser : transaction.getAmountForUsers()) {
                            amountForUsersNode.add(amountForUser);
                        }
                    }
                    if (transaction.getSplitPaymentType() != null) {
                        transactionNode.put("splitPaymentType", transaction.getSplitPaymentType());
                    }
                    outputArray.add(transactionNode);
                }
                commandNode.put("timestamp", timestamp);
                output.add(commandNode);
                return;
            }
        }
        ObjectNode commandNode = output.objectNode();
        commandNode.put("command", "printTransactions");
        ObjectNode outputNode = commandNode.putObject("output");
        outputNode.put("timestamp", timestamp);
        outputNode.put("description", "Account not found");
        commandNode.put("timestamp", timestamp);
        output.add(commandNode);
    }

    /**
     * This method prints the accounts of a user.
     *
     * @param users     the list of users
     * @param email     the email of the user
     * @param timestamp the timestamp of the command
     * @param output    the output array
     */
    public void printReport(final List<Users> users, final String email, final int timestamp,
                            final int startingTimestamp, final int endingTimestamp,
                            final String account, final ArrayNode output) {
        for (Users user : users) {
            for (Account acc : user.getAccounts()) {
                if (acc.getIBAN().equals(account)) {
                    ObjectNode commandNode = output.objectNode();
                    commandNode.put("command", "report");
                    ObjectNode outputNode = commandNode.putObject("output");
                    outputNode.put("IBAN", account);
                    outputNode.put("balance", acc.getBalance());
                    outputNode.put("currency", acc.getCurrency());
                    ArrayNode transactionsArray =
                            outputNode.putArray("transactions");
                    for (Transactions transaction : acc.getAcctransactions()) {
                        if (transaction.getTimestamp() >= startingTimestamp
                                && transaction.getTimestamp() <= endingTimestamp) {
                            ObjectNode transactionNode = transactionsArray.addObject();
                            transactionNode.put("timestamp", transaction.getTimestamp());
                            transactionNode.put("description", transaction.getDescription());
                            if (transaction.getAmount() != 0) {
                                transactionNode.put("amount",
                                        transaction.getAmount() + " " + transaction.getCurrency());
                            }
                            if (transaction.getAmountPayed() != 0) {
                                transactionNode.put("amount", transaction.getAmountPayed());
                            }
                            if (transaction.getTransferType() != null) {
                                transactionNode.put("transferType", transaction.getTransferType());
                            }
                            if (transaction.getRecieverIBAN() != null) {
                                transactionNode.put("receiverIBAN", transaction.getRecieverIBAN());
                            }
                            if (transaction.getSenderIBAN() != null) {
                                transactionNode.put("senderIBAN", transaction.getSenderIBAN());
                            }
                            if (transaction.getCommerciant() != null) {
                                transactionNode.put("commerciant", transaction.getCommerciant());
                            }
                            if (transaction.getCardHodler() != null) {
                                transactionNode.put("cardHolder", transaction.getCardHodler());
                            }
                            if (transaction.getCardNumber() != null) {
                                transactionNode.put("card", transaction.getCardNumber());
                            }
                            if (transaction.getAccount() != null) {
                                transactionNode.put("account", transaction.getAccount());
                            }
                            if (transaction.getIBANs() != null) {
                                if (transaction.getError() != null) {
                                    transactionNode.put("error", "Account "
                                            + transaction.getError()
                                            + " has insufficient funds for a split payment.");
                                }
                                if (transaction.getCurrency() != null) {
                                    transactionNode.put("currency", transaction.getCurrency());
                                }
                                ArrayNode involvedAccountsNode = transactionNode.putArray(
                                        "involvedAccounts");
                                for (String iBAN : transaction.getIBANs()) {
                                    involvedAccountsNode.add(iBAN);
                                }
                            }
                            if (transaction.getSplitDescription() != null) {
                                transactionNode.put("description", String.format("%s %.2f %s",
                                        transaction.getSplitDescription(),
                                        transaction.getAmountPayed()
                                                * transaction.getIBANs().size(),
                                        transaction.getCurrency()));
                            }
                        }
                    }
                    commandNode.put("timestamp", timestamp);
                    output.add(commandNode);
                    return;
                }
            }
        }
        ObjectNode commandNode = output.objectNode();
        commandNode.put("command", "report");
        ObjectNode outputNode = commandNode.putObject("output");
        outputNode.put("timestamp", timestamp);
        outputNode.put("description", "Account not found");
        commandNode.put("timestamp", timestamp);
        output.add(commandNode);
    }

    /**
     * This method prints the spending report of an account.
     *
     * @param users             the list of users
     * @param email             the email of the user
     * @param timestamp         the timestamp of the command
     * @param startingTimestamp the starting timestamp of the report
     * @param endingTimestamp   the ending timestamp of the report
     * @param account           the account IBAN
     * @param output            the output array
     */
    public void printSpendingReport(final List<Users> users, final String email,
                                    final int timestamp, final int startingTimestamp,
                                    final int endingTimestamp, final String account,
                                    final ArrayNode output) {
        for (Users user : users) {
            for (Account acc : user.getAccounts()) {
                if (acc.getIBAN().equals(account)) {
                    if (acc.getAccountType().equals("savings") && !acc.isHasInterestChanges()) {
                        ObjectNode commandNode = output.objectNode();
                        commandNode.put("command", "spendingsReport");
                        ObjectNode outputNode = commandNode.putObject("output");
                        outputNode.put("error",
                                "This kind of report is not supported for a saving account");
                        commandNode.put("timestamp", timestamp);
                        output.add(commandNode);
                        return;
                    }
                    ObjectNode commandNode = output.objectNode();
                    commandNode.put("command", "spendingsReport");
                    ObjectNode outputNode = commandNode.putObject("output");
                    outputNode.put("IBAN", account);
                    outputNode.put("balance", acc.getBalance());
                    ArrayNode commerciantsArray = outputNode.putArray("commerciants");
                    for (Commerciants commerciant : acc.getCommerciants()) {
                        double totalSpent = 0;
                        for (Transactions transaction : acc.getSpentTransactions()) {
                            if (transaction.getTimestamp() >= startingTimestamp
                                    && transaction.getTimestamp() <= endingTimestamp
                                    && transaction.getCommerciant().equals(commerciant.getName())) {
                                totalSpent += transaction.getAmountPayed();
                            }
                        }
                        if (commerciant.getTimestamp() >= startingTimestamp
                                && commerciant.getTimestamp() <= endingTimestamp) {
                            ObjectNode commerciantNode = commerciantsArray.addObject();
                            commerciantNode.put("commerciant", commerciant.getName());
                            commerciantNode.put("total", totalSpent);
                        }
                    }
                    outputNode.put("currency", acc.getCurrency());
                    ArrayNode transactionsArray = outputNode.putArray("transactions");
                    for (Transactions transaction : acc.getSpentTransactions()) {
                        if (transaction.getTimestamp() >= startingTimestamp
                                && transaction.getTimestamp() <= endingTimestamp) {
                            ObjectNode transactionNode = transactionsArray.addObject();
                            transactionNode.put("timestamp", transaction.getTimestamp());
                            transactionNode.put("description", transaction.getDescription());
                            if (transaction.getAmount() != 0) {
                                transactionNode.put("amount", transaction.getAmount());
                            }
                            if (transaction.getAmountPayed() != 0) {
                                transactionNode.put("amount", transaction.getAmountPayed());
                            }
                            if (transaction.getTransferType() != null) {
                                transactionNode.put("transferType", transaction.getTransferType());
                            }
                            if (transaction.getRecieverIBAN() != null) {
                                transactionNode.put("receiverIBAN", transaction.getRecieverIBAN());
                            }
                            if (transaction.getSenderIBAN() != null) {
                                transactionNode.put("senderIBAN", transaction.getSenderIBAN());
                            }
                            if (transaction.getCommerciant() != null) {
                                transactionNode.put("commerciant", transaction.getCommerciant());
                            }
                            if (transaction.getCardHodler() != null) {
                                transactionNode.put("cardHolder", transaction.getCardHodler());
                            }
                            if (transaction.getCardNumber() != null) {
                                transactionNode.put("card", transaction.getCardNumber());
                            }
                            if (transaction.getAccount() != null) {
                                transactionNode.put("account", transaction.getAccount());
                            }
                            if (transaction.getIBANs() != null) {
                                if (transaction.getError() != null) {
                                    transactionNode.put("error", "Account "
                                            + transaction.getError()
                                            + " has insufficient funds for a split payment.");
                                }
                                if (transaction.getCurrency() != null) {
                                    transactionNode.put("currency", transaction.getCurrency());
                                }
                                ArrayNode involvedAccountsNode = transactionNode.putArray(
                                        "involvedAccounts");
                                for (String iBAN : transaction.getIBANs()) {
                                    involvedAccountsNode.add(iBAN);
                                }
                            }
                            if (transaction.getSplitDescription() != null) {
                                transactionNode.put("description",
                                        String.format("%s %.2f %s",
                                                transaction.getSplitDescription(),
                                                transaction.getAmountPayed()
                                                        * transaction.getIBANs().size(),
                                                transaction.getCurrency()));
                            }
                        }
                    }
                    commandNode.put("timestamp", timestamp);
                    output.add(commandNode);
                    return;
                }
            }
        }
        ObjectNode commandNode = output.objectNode();
        commandNode.put("command", "spendingsReport");
        ObjectNode outputNode = commandNode.putObject("output");
        outputNode.put("timestamp", timestamp);
        outputNode.put("description", "Account not found");
        commandNode.put("timestamp", timestamp);
        output.add(commandNode);
    }

    /**
     * This method generates a business report for a specified account.
     *
     * @param users             the list of users
     * @param timestamp         the timestamp of the command
     * @param startingTimestamp the starting timestamp of the report
     * @param endingTimestamp   the ending timestamp of the report
     * @param account           the account IBAN
     * @param type              the type of the report
     * @param output            the output array
     */
    public void businessReport(final List<Users> users,
                               final int timestamp, final int startingTimestamp,
                               final int endingTimestamp, final String account,
                               final String type, final ArrayNode output) {
        for (Users user : users) {
            for (Account acc : user.getAccounts()) {
                if (acc.getIBAN().equals(account)) {
                    double totalSpentBusiness = 0;
                    double totalDepositedBusiness = 0;
                    ObjectNode commandNode = output.objectNode();
                    commandNode.put("command", "businessReport");
                    ObjectNode outputNode = commandNode.putObject("output");
                    outputNode.put("IBAN", account);
                    outputNode.put("balance", acc.getBalance());
                    outputNode.put("currency", acc.getCurrency());
                    outputNode.put("spending limit", acc.getBusiness().getSpendingLimit());
                    outputNode.put("deposit limit", acc.getBusiness().getDepositLimit());
                    outputNode.put("statistics type", type);
                    ArrayNode managersArray = outputNode.putArray("managers");
                    for (Users manager : acc.getBusiness().getManagers()) {
                        double totalSpent = 0;
                        double totalDeposited = 0;
                        for (Account ac : manager.getAccounts()) {
                            if (ac.getIBAN().equals(account) && ac.getAccountType().
                                    equals("business")) {
                                for (Transactions transaction : manager.getContract().
                                        getJobTransactions()) {
                                    if (transaction.getTimestamp() >= startingTimestamp
                                            && transaction.getTimestamp() <= endingTimestamp) {
                                        totalSpent += transaction.getAmountPayed();
                                        totalSpentBusiness += transaction.getAmountPayed();
                                    }
                                }
                            }
                        }
                        for (Account ac : manager.getAccounts()) {
                            if (ac.getIBAN().equals(account) && ac.getAccountType().
                                    equals("business")) {
                                for (Transactions transaction : manager.getContract().
                                        getJobTransactions()) {
                                    if (transaction.getTimestamp() >= startingTimestamp
                                            && transaction.getTimestamp() <= endingTimestamp) {
                                        totalDeposited += transaction.getAmountDeposited();
                                        totalDepositedBusiness += transaction.getAmountDeposited();
                                    }
                                }
                            }
                        }
                        ObjectNode managerNode = managersArray.addObject();
                        managerNode.put("username", manager.getLastName() + " "
                                + manager.getFirstName());
                        managerNode.put("spent", totalSpent);
                        managerNode.put("deposited", totalDeposited);
                    }
                    ArrayNode employeesArray = outputNode.putArray("employees");
                    for (Users employee : acc.getBusiness().getEmployees()) {
                        double totalSpent = 0;
                        double totalDeposited = 0;
                        for (Account ac : employee.getAccounts()) {
                            if (ac.getIBAN().equals(account) && ac.getAccountType().
                                    equals("business")) {
                                for (Transactions transaction : employee.getContract().
                                        getJobTransactions()) {
                                    if (transaction.getTimestamp() >= startingTimestamp
                                            && transaction.getTimestamp() <= endingTimestamp) {
                                        totalSpent += transaction.getAmountPayed();
                                        totalSpentBusiness += transaction.getAmountPayed();
                                    }
                                }
                            }
                        }
                        for (Account ac : employee.getAccounts()) {
                            if (ac.getIBAN().equals(account) && ac.getAccountType().
                                    equals("business")) {
                                for (Transactions transaction : employee.getContract().
                                        getJobTransactions()) {
                                    if (transaction.getTimestamp() >= startingTimestamp
                                            && transaction.getTimestamp() <= endingTimestamp) {
                                        totalDeposited += transaction.getAmountDeposited();
                                        totalDepositedBusiness += transaction.getAmountDeposited();
                                    }
                                }
                            }
                        }
                        ObjectNode employeeNode = employeesArray.addObject();
                        employeeNode.put("username", employee.getLastName()
                                + " " + employee.getFirstName());
                        employeeNode.put("spent", totalSpent);
                        employeeNode.put("deposited", totalDeposited);
                    }

                    outputNode.put("total spent", totalSpentBusiness);
                    outputNode.put("total deposited", totalDepositedBusiness);
                    commandNode.put("timestamp", timestamp);
                    output.add(commandNode);
                    return;
                }
            }
        }
        ObjectNode commandNode = output.objectNode();
        commandNode.put("command", "spendingsReport");
        ObjectNode outputNode = commandNode.putObject("output");
        outputNode.put("timestamp", timestamp);
        outputNode.put("description", "Account not found");
        commandNode.put("timestamp", timestamp);
        output.add(commandNode);
    }

    public static final double STANDARD_COMMISSION = 0.002;
    public static final double SILVER_COMMISSION = 0.001;
    public static final double FOOD_CASHBACK = 0.02;
    public static final double CLOTHES_CASHBACK = 0.05;
    public static final double TECH_CASHBACK = 0.1;
    public static final double SPENDING_THRESHOLD_1 = 0.001;
    public static final double SPENDING_THRESHOLD_2 = 0.003;
    public static final double SPENDING_THRESHOLD_3 = 0.005;
    public static final double SPENDING_THRESHOLD_4 = 0.002;
    public static final double SPENDING_THRESHOLD_5 = 0.004;
    public static final double SPENDING_THRESHOLD_6 = 0.0055;
    public static final double SPENDING_THRESHOLD_7 = 0.0025;
    public static final double SPENDING_THRESHOLD_8 = 0.005;
    public static final double SPENDING_THRESHOLD_9 = 0.007;
    public static final int MAX_TRANSACTIONS_CLOTHES = 5;
    public static final int MAX_TRANSACTIONS_TECH = 10;
    public static final int BASIC_AMOUNT = 100;
    public static final int SILVER_AMOUNT = 300;
    public static final int GOLD_AMOUNT = 500;

    /**
     * This method calculates the commission for a given account and amount.
     *
     * @param account       the account for which the commission is calculated
     * @param amount        the amount for which the commission is calculated
     * @param currency      the currency of the amount
     * @param exchangeRates the list of exchange rates
     * @return the commission rate
     */
    public double calculateCommision(final Account account, final double amount,
                                     final String currency,
                                     final List<ExchangeRates> exchangeRates) {
        double newAmount = amount;
        if (account.getAccountPlan().equals("standard")) {
            return STANDARD_COMMISSION;
        }
        if (account.getAccountPlan().equals("student")) {
            return 0;
        }
        if (account.getAccountPlan().equals("silver")) {
            if (!currency.equals("RON")) {
                for (ExchangeRates exchangeRate : exchangeRates) {
                    if (exchangeRate.getFrom().equals(currency)
                            && exchangeRate.getTo().equals("RON")) {
                        newAmount = amount * exchangeRate.getRate();
                    }
                }
            }
            if (newAmount > GOLD_AMOUNT) {
                return SILVER_COMMISSION;
            }
            return 0;
        }
        if (account.getAccountPlan().equals("gold")) {
            return 0;
        }
        return 0;
    }

    /**
     * This method calculates the cashback for a given account and amount.
     *
     * @param account       the account for which the cashback is calculated
     * @param amount        the amount for which the cashback is calculated
     * @param currency      the currency of the amount
     * @param exchangeRates the list of exchange rates
     * @param commerciants  the list of commerciants
     * @param merchant      the merchant for which the cashback is calculated
     * @return the cashback amount
     */
    public double calculateCashback(final Account account, final double amount,
                                    final String currency, final List<ExchangeRates> exchangeRates,
                                    final List<Commerciants> commerciants, final String merchant) {
        double newAmount = amount;
        if (!currency.equals("RON")) {
            for (ExchangeRates exchangeRate : exchangeRates) {
                if (exchangeRate.getFrom().equals(currency)
                        && exchangeRate.getTo().equals("RON")) {
                    newAmount = amount * exchangeRate.getRate();
                }
            }
        }
        for (Commerciants c : commerciants) {
            if (c.getName().equals(merchant)) {
                if (c.getCashbackStrategy().equals("nrOfTransactions")) {
                    account.setNrOfTransactionsNR(account.getNrOfTransactionsNR() + 1);
                    if (c.getType().equals("Food")) {
                        if (account.getNrOfTransactionsNR() >= 2
                                && !account.isHasUsedFoodCashback()) {
                            account.setHasUsedFoodCashback(true);
                            return FOOD_CASHBACK;
                        }
                    }
                    if (c.getType().equals("Clothes")) {
                        if (account.getNrOfTransactionsNR() >= MAX_TRANSACTIONS_CLOTHES
                                && !account.isHasUsedClothesCashback()) {
                            account.setHasUsedClothesCashback(true);
                            return CLOTHES_CASHBACK;
                        }
                    }
                    if (c.getType().equals("Tech")) {
                        if (account.getNrOfTransactionsNR() >= MAX_TRANSACTIONS_TECH
                                && !account.isHasUsedTechCashback()) {
                            account.setHasUsedTechCashback(true);
                            return TECH_CASHBACK;
                        }
                    }
                }
                if (c.getCashbackStrategy().equals("spendingThreshold")) {
                    if (newAmount >= BASIC_AMOUNT && newAmount < SILVER_AMOUNT) {
                        if (account.getAccountPlan().equals("standard")
                                || account.getAccountPlan().equals("student")) {
                            return SPENDING_THRESHOLD_1;
                        }
                        if (account.getAccountPlan().equals("silver")) {
                            return SPENDING_THRESHOLD_2;
                        }
                        if (account.getAccountPlan().equals("gold")) {
                            return SPENDING_THRESHOLD_3;
                        }
                    } else if (newAmount >= SILVER_AMOUNT && newAmount < GOLD_AMOUNT) {
                        if (account.getAccountPlan().equals("standard")
                                || account.getAccountPlan().equals("student")) {
                            return SPENDING_THRESHOLD_4;
                        }
                        if (account.getAccountPlan().equals("silver")) {
                            return SPENDING_THRESHOLD_5;
                        }
                        if (account.getAccountPlan().equals("gold")) {
                            return SPENDING_THRESHOLD_6;
                        }
                    } else if (newAmount >= GOLD_AMOUNT) {
                        if (account.getAccountPlan().equals("standard")
                                || account.getAccountPlan().equals("student")) {
                            return SPENDING_THRESHOLD_7;
                        }
                        if (account.getAccountPlan().equals("silver")) {
                            return SPENDING_THRESHOLD_8;
                        }
                        if (account.getAccountPlan().equals("gold")) {
                            return SPENDING_THRESHOLD_9;
                        }
                    }
                }
            }
        }
        return 0;
    }

    /**
     * This method adds an account to a user.
     *
     * @param users        the list of users
     * @param email        the email of the user
     * @param currency     the currency of the account
     * @param accountType  the type of the account
     * @param timestamp    the timestamp of the command
     * @param interestRate the interest rate of the account
     */
    public void addAccount(final List<Users> users, final String email,
                           final String currency, final String accountType,
                           final int timestamp, final double interestRate,
                           final List<ExchangeRates>
                                   exchangeRates) {
        for (Users user : users) {
            if (user.getEmail().equals(email)) {
                Account account = new Account(currency, accountType,
                        timestamp, interestRate);
                account.setAccountPlan("standard");
                if (user.getOccupation().equals("student")) {
                    account.setAccountPlan("student");
                }
                account.setAccountPlan(user.getStrongestPlan());
                if (account.getAccountType().equals("business")) {
                    account.getBusiness().setTotalDeposited(0);
                    account.getBusiness().setTotalSpent(0);
                    double limit = GOLD_AMOUNT;
                    if (!account.getCurrency().equals("RON")) {
                        for (ExchangeRates exchangeRate : exchangeRates) {
                            if (exchangeRate.getFrom().equals("RON")
                                    && exchangeRate.getTo().
                                    equals(account.getCurrency())) {
                                limit *= exchangeRate.getRate();
                            }
                        }
                    }
                    account.getBusiness().setDepositLimit(limit);
                    account.getBusiness().setSpendingLimit(limit);
                }
                account.getAcctransactions().add(new Transactions.Builder().
                        setTimestamp(timestamp).
                        setDescription("New account created").build());
                user.getAccounts().add(account);
                user.getTransactions().add(new Transactions.Builder().
                        setTimestamp(timestamp).setDescription("New account created").
                        build());
                return;
            }
        }
    }

    /**
     * This method adds a card to an account.
     *
     * @param users     the list of users
     * @param email     the email of the user
     * @param account   the account IBAN
     * @param timestamp the timestamp of the command
     * @param isOneTime if the card is one time
     */
    public void addCard(final List<Users> users, final String email,
                        final String account, final int timestamp,
                        final boolean isOneTime) {
        for (Users user : users) {
            if (user.getEmail().equals(email)) {
                for (Account acc : user.getAccounts()) {
                    if (acc.getIBAN().equals(account)) {
                        Card card = new Card();
                        card.setOneTime(isOneTime);
                        acc.getCards().add(card);
                        acc.getAcctransactions().add(new Transactions.Builder().
                                setTimestamp(timestamp).
                                setCardHodler(email).setAccount(acc.getIBAN()).
                                setCardNumber(card.getCardNumber()).
                                setDescription("New card created").build());
                        user.getTransactions().add(new Transactions.Builder().
                                setTimestamp(timestamp).setCardHodler(email).
                                setAccount(acc.getIBAN()).
                                setCardNumber(card.getCardNumber()).
                                setDescription("New card created").build());
                    }
                }
            }
        }
    }

    /**
     * This method adds funds to an account.
     *
     * @param users       the list of users
     * @param accountIBAN the account IBAN
     * @param amount      the amount to be added
     */
    public void addFunds(final List<Users> users, final String email,
                         final String accountIBAN, final double amount,
                         final int timestamp) {
        for (Users user : users) {
            if (user.getEmail().equals(email)) {
                for (Account account : user.getAccounts()) {
                    if (account.getIBAN().equals(accountIBAN)) {
                        account.setBalance(account.getBalance() + amount);
                        if (account.getAccountType().equals("business")
                                && user.getContract() != null) {
                            user.getContract().getJobTransactions().
                                    add(new Transactions.Builder().
                                            setTimestamp(timestamp).
                                            setAmountDeposited(amount).build());
                        }
                        return;
                    }
                }
            }
        }
    }

    /**
     * This method deletes an account.
     *
     * @param users     the list of users
     * @param email     the email of the user
     * @param iBAN      the account IBAN
     * @param timestamp the timestamp of the command
     * @param output    the output array
     */
    public void deleteAccount(final List<Users> users, final String email,
                              final String iBAN, final int timestamp,
                              final ArrayNode output) {
        for (Users user : users) {
            if (user.getEmail().equals(email)) {
                for (Account account : user.getAccounts()) {
                    if (account.getIBAN().equals(iBAN)) {
                        if (account.getBalance() > 0) {
                            ObjectNode commandNode = output.objectNode();
                            commandNode.put("command", "deleteAccount");
                            ObjectNode outputNode = commandNode.putObject("output");
                            outputNode.put("timestamp", timestamp);
                            outputNode.put("error",
                                    "Account couldn't be deleted "
                                            + "- see org.poo.transactions for details");
                            commandNode.put("timestamp", timestamp);
                            output.add(commandNode);
                            user.getTransactions().add(new Transactions.Builder().
                                    setTimestamp(timestamp).
                                    setDescription("Account couldn't be deleted "
                                            + "- there are funds remaining").
                                    build());
                            account.getAcctransactions().add(new Transactions.Builder().
                                    setTimestamp(timestamp).
                                    setDescription("Account couldn't be deleted "
                                            + "- there are funds remaining").
                                    build());
                            return;
                        }
                        user.getAccounts().remove(account);
                        ObjectNode commandNode = output.objectNode();
                        commandNode.put("command", "deleteAccount");
                        ObjectNode outputNode = commandNode.putObject("output");
                        outputNode.put("timestamp", timestamp);
                        outputNode.put("success", "Account deleted");
                        commandNode.put("timestamp", timestamp);
                        output.add(commandNode);
                        return;
                    }
                }
            }
        }
        ObjectNode commandNode = output.objectNode();
        commandNode.put("command", "deleteAccount");
        ObjectNode outputNode = commandNode.putObject("output");
        outputNode.put("timestamp", timestamp);
        outputNode.put("description", "User not found");
        commandNode.put("timestamp", timestamp);
        output.add(commandNode);
    }

    /**
     * This method deletes a card.
     *
     * @param users      the list of users
     * @param email      the email of the user
     * @param cardNumber the card number
     * @param timestamp  the timestamp of the command
     * @param output     the output array
     */
    public void deleteCard(final List<Users> users, final String email,
                           final String cardNumber, final int timestamp,
                           final ArrayNode output) {
        for (Users user : users) {
            if (user.getEmail().equals(email)) {
                for (Account account : user.getAccounts()) {
                    for (Card card : account.getCards()) {
                        if (card.getCardNumber().equals(cardNumber)) {
                            account.getCards().remove(card);
                            user.getTransactions().add(new Transactions.Builder().
                                    setTimestamp(timestamp).
                                    setDescription("The card has been destroyed").
                                    setCardHodler(email).
                                    setAccount(account.getIBAN()).
                                    setCardNumber(cardNumber).build());
                            return;
                        }
                    }
                }
                return;
            }
        }
        ObjectNode commandNode = output.objectNode();
        commandNode.put("command", "deleteCard");
        ObjectNode outputNode = commandNode.putObject("output");
        outputNode.put("timestamp", timestamp);
        outputNode.put("description", "User not found");
        commandNode.put("timestamp", timestamp);
        output.add(commandNode);
    }

    /**
     * This method pays online.
     *
     * @param cardNumber    the card number
     * @param amount        the amount to be paid
     * @param currency      the currency of the payment
     * @param timestamp     the timestamp of the command
     * @param email         the email of the user
     * @param description   the description of the payment
     * @param merchant      the merchant
     * @param users         the list of users
     * @param exchangeRates the list of exchange rates
     * @param output        the output array
     */
    public void payOnline(final String cardNumber, final double amount,
                          final String currency, final int timestamp,
                          final String email, final String description,
                          final String merchant, final List<Users> users,
                          final List<ExchangeRates> exchangeRates, final
                          List<Commerciants> commerciants,
                          final ArrayNode output) {
        double newAmount = amount;
        if (amount == 0) {
            return;
        }
        for (Users user : users) {
            if (user.getEmail().equals(email)) {
                for (Account account : user.getAccounts()) {
                    for (Card card : account.getCards()) {
                        if (card.getCardNumber().equals(cardNumber)) {
                            if (!card.isFrozen()) {
                                if (!account.getCurrency().equals(currency)) {
                                    for (ExchangeRates exchangeRate : exchangeRates) {
                                        if (exchangeRate.getFrom().equals(currency)
                                                && exchangeRate.getTo().
                                                equals(account.getCurrency())) {
                                            newAmount = amount * exchangeRate.getRate();
                                        }
                                    }
                                }
                                double commision = calculateCommision(account, amount,
                                        currency, exchangeRates);
                                double cashback = calculateCashback(account, amount,
                                        currency, exchangeRates, commerciants, merchant);
                                if (account.getBalance() >= newAmount + newAmount
                                        * commision - newAmount * cashback) {
                                    boolean found = false;
                                    double cashbackAmount = 0;
                                    for (Commerciants c : account.getCommerciants()) {
                                        if (c.getName().equals(merchant)) {
                                            found = true;
                                            c.setAmountSpent(c.getAmountSpent()
                                                    + newAmount);
                                        }
                                    }
                                    if (!found) {
                                        for (Commerciants c : commerciants) {
                                            if (c.getName().equals(merchant)) {
                                                account.getCommerciants().add(c);
                                                c.setTimestamp(timestamp);
                                                c.setAmountSpent(newAmount);
                                            }
                                        }
                                        account.getCommerciants().sort(
                                                Comparator.comparing(
                                                        Commerciants::getName));
                                    }
                                    if (account.getMinimumBalance() >= account.
                                            getBalance()
                                            - newAmount) {
                                        card.setFrozen(true);
                                        card.setStatus("frozen");
                                        user.getTransactions().add(new Transactions.
                                                Builder().
                                                setTimestamp(timestamp).
                                                setDescription("The card is frozen").
                                                build());
                                        return;
                                    }
                                    for (Commerciants c : account.getCommerciants()) {
                                        if (c.getName().equals(merchant)
                                                && c.getCashbackStrategy().
                                                equals("spendingThreshold")) {
                                            account.setCashbackThresholdSpent(
                                                    account.getCashbackThresholdSpent()
                                                            + newAmount);
                                            cashbackAmount = account.
                                                    getCashbackThresholdSpent();
                                        }
                                    }
                                    account.setBalance(account.getBalance() - newAmount);
                                    account.setBalance(account.getBalance()
                                            - newAmount * commision);
                                    if (cashbackAmount > 0) {
                                        account.setBalance(account.getBalance()
                                                + cashbackAmount * cashback);
                                    } else {
                                        account.setBalance(account.getBalance()
                                                + newAmount * cashback);
                                    }
                                    account.getSpentTransactions().add(new Transactions.Builder()
                                            .setTimestamp(timestamp).setDescription("Card payment")
                                            .setAmountPayed(newAmount)
                                            .setCurrency(account.getCurrency())
                                            .setCommerciant(merchant).build());
                                    account.getAcctransactions().add(new Transactions.Builder()
                                            .setTimestamp(timestamp)
                                            .setDescription("Card payment")
                                            .setAmountPayed(newAmount)
                                            .setCurrency(account.getCurrency())
                                            .setCommerciant(merchant).build());
                                    if (account.getAccountType().equals("business")
                                            && user.getContract() != null) {
                                        user.getContract().getJobTransactions().add(
                                                new Transactions.Builder().
                                                        setTimestamp(timestamp).
                                                        setAmountPayed(newAmount).build());
                                    }
                                    user.getTransactions().add(new Transactions.Builder()
                                            .setTimestamp(timestamp)
                                            .setDescription("Card payment")
                                            .setAmountPayed(newAmount)
                                            .setCurrency(account.getCurrency())
                                            .setCommerciant(merchant).build());
                                    if (card.isOneTime()) {
                                        account.getCards().remove(card);
                                        user.getTransactions().add(new Transactions.Builder()
                                                .setTimestamp(timestamp)
                                                .setDescription("The card has been destroyed")
                                                .setCardHodler(email)
                                                .setAccount(account.getIBAN())
                                                .setCardNumber(cardNumber).build());
                                        addCard(users, email, account.getIBAN(),
                                                timestamp, true);
                                    }
                                } else {
                                    user.getTransactions().add(new Transactions.Builder()
                                            .setTimestamp(timestamp)
                                            .setDescription("Insufficient funds").build());
                                }
                                return;
                            } else {
                                user.getTransactions().add(new Transactions.Builder()
                                        .setTimestamp(timestamp)
                                        .setDescription("The card is frozen").build());
                                return;
                            }
                        }
                    }
                }
                ObjectNode commandNode = output.objectNode();
                commandNode.put("command", "payOnline");
                ObjectNode outputNode = commandNode.putObject("output");
                outputNode.put("timestamp", timestamp);
                outputNode.put("description", "Card not found");
                commandNode.put("timestamp", timestamp);
                output.add(commandNode);
            }
        }
    }

    /**
     * This method sends money.
     *
     * @param users               the list of users
     * @param exchangeRates       the list of exchange rates
     * @param email               the email of the user
     * @param senderAliasOrIBAN   the sender alias or IBAN
     * @param receiverAliasOrIBAN the receiver alias or IBAN
     * @param amount              the amount to be sent
     * @param currency            the currency of the payment
     * @param description         the description of the payment
     * @param timestamp           the timestamp of the command
     */
    public void sendMoney(final List<Users> users, final List<ExchangeRates> exchangeRates,
                          final String email, final String senderAliasOrIBAN,
                          final String receiverAliasOrIBAN, final double amount,
                          final String currency, final String description, final int timestamp,
                          final ArrayNode output) {
        double newAmount = amount;

        String senderIBAN = senderAliasOrIBAN;
        String receiverIBAN = getIBANFromAliasOrIBAN(users, receiverAliasOrIBAN);

        for (Users user : users) {
            if (user.getEmail().equals(email)) {
                for (Account account : user.getAccounts()) {
                    if (account.getIBAN().equals(senderIBAN)) {
                        for (Users receiver : users) {
                            for (Account receiverAccount : receiver.getAccounts()) {
                                if (receiverAccount.getIBAN().equals(receiverIBAN)) {
                                    double commision = calculateCommision(account,
                                            amount, account.getCurrency(), exchangeRates);
                                    if (account.getBalance() >= amount + amount * commision) {
                                        account.setBalance(account.getBalance()
                                                - amount - amount * commision);
                                        if (!account.getCurrency().
                                                equals(receiverAccount.getCurrency())) {
                                            for (ExchangeRates exchangeRate : exchangeRates) {
                                                if (exchangeRate.getFrom().
                                                        equals(account.getCurrency())
                                                        && exchangeRate.getTo()
                                                        .equals(receiverAccount.getCurrency())) {
                                                    newAmount = amount * exchangeRate.getRate();
                                                }
                                            }
                                        }
                                        receiverAccount.setBalance(receiverAccount.getBalance()
                                                + newAmount);
                                        account.getAcctransactions().add(new Transactions.Builder().
                                                setTimestamp(timestamp).setTransferType("sent").
                                                setDescription(description).setAmount(amount).
                                                setCurrency(account.getCurrency()).
                                                setRecieverIBAN(receiverIBAN).
                                                setSenderIBAN(senderIBAN).build());
                                        user.getTransactions().add(new Transactions.Builder()
                                                .setTimestamp(timestamp).setTransferType("sent").
                                                setDescription(description)
                                                .setAmount(amount)
                                                .setCurrency(account.getCurrency())
                                                .setRecieverIBAN(receiverIBAN).
                                                setSenderIBAN(senderIBAN).build());
                                        receiver.getTransactions().add(new Transactions.Builder()
                                                .setTimestamp(timestamp).
                                                setTransferType("received").
                                                setDescription(description).
                                                setAmount(newAmount).
                                                setCurrency(receiverAccount.getCurrency())
                                                .setRecieverIBAN(receiverIBAN).
                                                setSenderIBAN(senderIBAN).build());
                                        receiverAccount.getAcctransactions().
                                                add(new Transactions.Builder()
                                                        .setTimestamp(timestamp).
                                                        setTransferType("received").
                                                        setDescription(description).
                                                        setAmount(newAmount).
                                                        setCurrency(receiverAccount.
                                                                getCurrency()).
                                                        setRecieverIBAN(receiverIBAN).
                                                        setSenderIBAN(senderIBAN).build());
                                        return;
                                    } else {
                                        user.getTransactions().add(new Transactions.Builder()
                                                .setTimestamp(timestamp).
                                                setDescription("Insufficient funds").
                                                build());
                                        account.getAcctransactions().add(new Transactions.Builder()
                                                .setTimestamp(timestamp)
                                                .setDescription("Insufficient funds")
                                                .build());
                                        return;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        ObjectNode commandNode = output.objectNode();
        commandNode.put("command", "sendMoney");
        ObjectNode outputNode = commandNode.putObject("output");
        outputNode.put("timestamp", timestamp);
        outputNode.put("description", "User not found");
        commandNode.put("timestamp", timestamp);
        output.add(commandNode);
    }

    /**
     * This method gets the IBAN from an Alias.
     *
     * @param users       the list of users
     * @param aliasOrIBAN the alias or IBAN of the account
     */
    private String getIBANFromAliasOrIBAN(final List<Users> users, final String aliasOrIBAN) {
        for (Users user : users) {
            for (Alias alias : user.getAliases()) {
                if (alias.getAlias().equals(aliasOrIBAN)) {
                    return alias.getIBAN();
                }
            }
        }
        return aliasOrIBAN;
    }

    /**
     * This method adds an alias to an account.
     *
     * @param users     the list of users
     * @param email     the email of the user
     * @param alias     the alias to be added
     * @param iBAN      the IBAN of the account
     * @param timestamp the timestamp of the command
     * @param output    the output array
     */
    public void addAlias(final List<Users> users, final String email,
                         final String alias, final String iBAN,
                         final int timestamp, final ArrayNode output) {
        for (Users user : users) {
            if (user.getEmail().equals(email)) {
                for (Account account : user.getAccounts()) {
                    if (account.getIBAN().equals(iBAN)) {
                        Alias newAlias = new Alias(alias, iBAN);
                        user.getAliases().add(newAlias);
                        return;
                    }
                }
            }
        }
        ObjectNode commandNode = output.objectNode();
        commandNode.put("command", "setAlias");
        ObjectNode outputNode = commandNode.putObject("output");
        outputNode.put("timestamp", timestamp);
        outputNode.put("description", "User not found");
        commandNode.put("timestamp", timestamp);
        output.add(commandNode);
    }

    /**
     * This method checks the status of a card.
     *
     * @param cardNumber the card number
     * @param email      the email of the user
     * @param output     the output array
     * @param users      the list of users
     * @param timestamp  the timestamp of the command
     */
    public void checkCardStatus(final String cardNumber, final String email,
                                final ArrayNode output, final List<Users> users,
                                final int timestamp) {
        for (Users user : users) {
            for (Account account : user.getAccounts()) {
                for (Card card : account.getCards()) {
                    if (card.getCardNumber().equals(cardNumber)) {
                        if (account.getMinimumBalance() + warningAmount < account.getBalance()) {
                            return;
                        }
                        if (account.getBalance() <= account.getMinimumBalance() + warningAmount) {
                            user.getTransactions().add(new Transactions.Builder()
                                    .setTimestamp(timestamp).
                                    setDescription("You have reached the minimum amount "
                                            + "of funds, the card will be frozen").build());
                            return;
                        }
                        if (card.isFrozen()) {
                            user.getTransactions().
                                    add(new Transactions.Builder().setTimestamp(timestamp).
                                            setDescription("The card is frozen").build());
                            return;
                        }
                    }
                }
            }
        }
        ObjectNode commandNode = output.objectNode();
        commandNode.put("command", "checkCardStatus");
        ObjectNode outputNode = commandNode.putObject("output");
        outputNode.put("timestamp", timestamp);
        outputNode.put("description", "Card not found");
        commandNode.put("timestamp", timestamp);
        output.add(commandNode);
    }

    /**
     * This method sets the minimum balance of an account.
     *
     * @param amount    the amount to be set
     * @param email     the email of the user
     * @param iBAN      the IBAN of the account
     * @param timestamp the timestamp of the command
     * @param users     the list of users
     */
    public void setMinimumBalance(final double amount, final String email,
                                  final String iBAN, final int timestamp,
                                  final List<Users> users) {
        for (Users user : users) {
            for (Account account : user.getAccounts()) {
                if (account.getIBAN().equals(iBAN)) {
                    account.setMinimumBalance(amount);
                    return;
                }
            }
        }
    }

    /**
     * This method creates a custom split payment.
     *
     * @param currency      the currency of the payment
     * @param iBANs         the list of IBANs involved in the split payment
     * @param users         the list of users
     * @param splitAmounts  the list of amounts to be split
     * @param splitPayments the list of split payment details
     * @param timestamp     the timestamp of the command
     * @param type          the type of the split payment
     */
    public void createCustomSplitPayment(final String currency,
                                         final List<String> iBANs,
                                         final List<Users> users,
                                         final List<Double> splitAmounts,
                                         final List<List<SplitPaymentDetails>> splitPayments,
                                         final int timestamp, final String type) {
        ArrayList<SplitPaymentDetails> splitPaymentDetails = new ArrayList<>();
        double totalAmount = 0;
        for (String ibans : iBANs) {
            for (Users user : users) {
                for (Account account : user.getAccounts()) {
                    if (account.getIBAN().equals(ibans)) {
                        SplitPaymentDetails splitPaymentDetail = new SplitPaymentDetails();
                        splitPaymentDetail.setIBAN(ibans);
                        splitPaymentDetail.setAmount(splitAmounts.get(iBANs.indexOf(ibans)));
                        totalAmount += splitAmounts.get(iBANs.indexOf(ibans));
                        splitPaymentDetail.setCurrency(currency);
                        splitPaymentDetail.setTimestamp(timestamp);
                        splitPaymentDetail.setEmail(user.getEmail());
                        splitPaymentDetails.add(splitPaymentDetail);
                        splitPaymentDetail.setType(type);
                    }
                }
            }
        }
        totalAmount /= iBANs.size();
        for (SplitPaymentDetails splitPayment : splitPaymentDetails) {
            splitPayment.setAllAmount(totalAmount);
        }
        if (splitPaymentDetails.size() == iBANs.size()) {
            splitPayments.add(splitPaymentDetails);
            return;
        }
    }

    /**
     * This method creates an equal split payment.
     *
     * @param currency      the currency of the payment
     * @param iBANs         the list of IBANs involved in the split payment
     * @param users         the list of users
     * @param amount        the amount to be split
     * @param splitPayments the list of split payment details
     * @param timestamp     the timestamp of the command
     * @param type          the type of the split payment
     */
    public void createEqualSplitPayment(final String currency, final List<String> iBANs,
                                        final List<Users> users, final double amount,
                                        final List<List<SplitPaymentDetails>> splitPayments,
                                        final int timestamp, final String type) {
        List<SplitPaymentDetails> splitPaymentDetails = new ArrayList<>();
        for (String iban : iBANs) {
            for (Users user : users) {
                for (Account account : user.getAccounts()) {
                    if (account.getIBAN().equals(iban)) {
                        SplitPaymentDetails splitPaymentDetail = new SplitPaymentDetails();
                        splitPaymentDetail.setIBAN(iban);
                        splitPaymentDetail.setAmount(amount / iBANs.size());
                        splitPaymentDetail.setAllAmount(amount);
                        splitPaymentDetail.setCurrency(currency);
                        splitPaymentDetail.setEmail(user.getEmail());
                        splitPaymentDetail.setTimestamp(timestamp);
                        splitPaymentDetail.setType(type);
                        splitPaymentDetails.add(splitPaymentDetail);
                    }
                }
            }
        }
        if (splitPaymentDetails.size() == iBANs.size()) {
            splitPayments.add(splitPaymentDetails);
        }
    }

    /**
     * This method accepts a split payment.
     *
     * @param splitPaymentDetails the list of split payment details
     * @param email               the email of the user
     * @param timestamp           the timestamp of the command
     * @param users               the list of users
     * @param exchangeRates       the list of exchange rates
     * @param type                the type of the split payment
     */
    public void acceptSplitPayment(final List<List<SplitPaymentDetails>> splitPaymentDetails,
                                   final String email,
                                   final int timestamp, final List<Users> users,
                                   final List<ExchangeRates> exchangeRates,
                                   final String type) {
        for (List<SplitPaymentDetails> splitPaymentDetail : splitPaymentDetails) {
            for (SplitPaymentDetails splitPayment : splitPaymentDetail) {
                if (splitPayment.getEmail().equals(email) && splitPayment.getType().
                        equals(type)) {
                    splitPayment.setDidAccept(true);
                }
            }
            boolean allPeopleAccepted = true;
            for (SplitPaymentDetails splitPayment : splitPaymentDetail) {
                if (!splitPayment.getDidAccept()) {
                    allPeopleAccepted = false;
                }
            }
            if (allPeopleAccepted) {
                splitPayment(exchangeRates, users, splitPaymentDetail);
                splitPaymentDetails.remove(splitPaymentDetail);
                return;
            }
        }
    }

    /**
     * This method splits a payment.
     *
     * @param exchangeRates       the list of exchange rates
     * @param users               the list of users
     * @param splitPaymentDetails the list of split payment details
     */
    public void splitPayment(final List<ExchangeRates> exchangeRates,
                             final List<Users> users,
                             final List<SplitPaymentDetails> splitPaymentDetails) {
        boolean tooPoor = false;
        String faultyIBAN = "";

        ArrayList<String> allIBANs = new ArrayList<>();
        for (SplitPaymentDetails splitPayment : splitPaymentDetails) {
            allIBANs.add(splitPayment.getIBAN());
        }

        ArrayList<Double> amounts = new ArrayList<>();
        for (SplitPaymentDetails splitPayment : splitPaymentDetails) {
            amounts.add(splitPayment.getAmount());
        }

        for (SplitPaymentDetails splitPayment : splitPaymentDetails) {
            for (Users user : users) {
                for (Account account : user.getAccounts()) {
                    if (account.getIBAN().equals(splitPayment.getIBAN())) {
                        double newAmount = splitPayment.getAmount();
                        if (!account.getCurrency().equals(splitPayment.getCurrency())) {
                            for (ExchangeRates exchangeRate : exchangeRates) {
                                if (exchangeRate.getFrom().
                                        equals(splitPayment.getCurrency())
                                        && exchangeRate.getTo().
                                        equals(account.getCurrency())) {
                                    newAmount = splitPayment.getAmount()
                                            * exchangeRate.getRate();
                                    break;
                                }
                            }
                        }
                        if (account.getBalance() < newAmount) {
                            tooPoor = true;
                            faultyIBAN = splitPayment.getIBAN();
                            break;
                        }
                    }
                }
                if (tooPoor) {
                    break;
                }
            }
            if (tooPoor) {
                break;
            }
        }

        if (tooPoor) {
            for (SplitPaymentDetails splitPayment : splitPaymentDetails) {
                for (Users user : users) {
                    for (Account account : user.getAccounts()) {
                        if (account.getIBAN().equals(splitPayment.getIBAN())) {
                            if (splitPayment.getType().equals("custom")) {
                                user.getTransactions().add(new Transactions.Builder()
                                        .setTimestamp(splitPayment.getTimestamp())
                                        .setError(faultyIBAN)
                                        .setIBANs(allIBANs)
                                        .setSplitDescription("Split payment of")
                                        .setSplitPaymentType(splitPayment.getType())
                                        .setAmountForUsers(amounts)
                                        .setAmountPayedSplit(splitPayment.getAllAmount())
                                        .setCurrency(splitPayment.getCurrency()).build());
                                account.getAcctransactions().add(new Transactions.Builder()
                                        .setTimestamp(splitPayment.getTimestamp())
                                        .setError(faultyIBAN)
                                        .setIBANs(allIBANs)
                                        .setSplitDescription("Split payment of")
                                        .setSplitPaymentType(splitPayment.getType())
                                        .setAmountForUsers(amounts)
                                        .setAmountPayedSplit(splitPayment.getAllAmount())
                                        .setCurrency(splitPayment.getCurrency()).build());
                            } else {
                                user.getTransactions().add(new Transactions.Builder()
                                        .setTimestamp(splitPayment.getTimestamp())
                                        .setError(faultyIBAN)
                                        .setIBANs(allIBANs)
                                        .setSplitDescription("Split payment of")
                                        .setSplitPaymentType(splitPayment.getType())
                                        .setAmountPayed(amounts.get(0))
                                        .setAmountPayedSplit(splitPayment.getAllAmount()
                                                / splitPaymentDetails.size())
                                        .setCurrency(splitPayment.getCurrency()).build());
                                account.getAcctransactions().add(new Transactions.Builder()
                                        .setTimestamp(splitPayment.getTimestamp())
                                        .setError(faultyIBAN)
                                        .setIBANs(allIBANs)
                                        .setSplitDescription("Split payment of")
                                        .setSplitPaymentType(splitPayment.getType())
                                        .setAmountPayed(amounts.get(0))
                                        .setAmountPayedSplit(splitPayment.getAllAmount()
                                                / splitPaymentDetails.size())
                                        .setCurrency(splitPayment.getCurrency()).build());
                            }
                        }
                    }
                }
            }
        } else {
            for (SplitPaymentDetails splitPayment : splitPaymentDetails) {
                for (Users user : users) {
                    for (Account account : user.getAccounts()) {
                        if (account.getIBAN().equals(splitPayment.getIBAN())) {
                            double newAmount = splitPayment.getAmount();
                            if (!account.getCurrency().equals(splitPayment.getCurrency())) {
                                for (ExchangeRates exchangeRate : exchangeRates) {
                                    if (exchangeRate.getFrom().equals(splitPayment.getCurrency())
                                            && exchangeRate.getTo().equals(account.getCurrency())) {
                                        newAmount = splitPayment.getAmount()
                                                * exchangeRate.getRate();
                                        break;
                                    }
                                }
                            }
                            account.setBalance(account.getBalance() - newAmount);
                            user.getTransactions().add(new Transactions.Builder()
                                    .setTimestamp(splitPayment.getTimestamp())
                                    .setSplitDescription("Split payment of")
                                    .setSplitPaymentType(splitPayment.getType())
                                    .setAmountForUsers(amounts)
                                    .setAmountPayedSplit(splitPayment.getAllAmount())
                                    .setCurrency(splitPayment.getCurrency())
                                    .setIBANs(allIBANs).build());
                            account.getAcctransactions().add(new Transactions.Builder()
                                    .setTimestamp(splitPayment.getTimestamp())
                                    .setSplitDescription("Split payment of")
                                    .setSplitPaymentType(splitPayment.getType())
                                    .setAmountForUsers(amounts)
                                    .setAmountPayedSplit(splitPayment.getAllAmount())
                                    .setCurrency(splitPayment.getCurrency())
                                    .setIBANs(allIBANs).build());
                        }
                    }
                }
            }
        }

    }

    /**
     * This method changes the interest rate of a savings account.
     *
     * @param users           the list of users
     * @param email           the email of the user
     * @param accountIBAN     the IBAN of the account
     * @param timestamp       the timestamp of the command
     * @param newInterestRate the new interest rate to be set
     * @param output          the output array
     */
    public void changeInterestRate(final List<Users> users, final String email,
                                   final String accountIBAN, final int timestamp,
                                   final double newInterestRate, final ArrayNode output) {
        for (Users user : users) {
            for (Account account : user.getAccounts()) {
                if (account.getIBAN().equals(accountIBAN)) {
                    if (!account.getAccountType().equals("savings")) {
                        ObjectNode commandNode = output.objectNode();
                        commandNode.put("command", "changeInterestRate");
                        ObjectNode outputNode = commandNode.putObject("output");
                        outputNode.put("timestamp", timestamp);
                        outputNode.put("description", "This is not a savings account");
                        commandNode.put("timestamp", timestamp);
                        output.add(commandNode);
                        return;
                    }
                    account.setInterestRate(newInterestRate);
                    account.setHasInterestChanges(true);
                    user.getTransactions().add(new Transactions.Builder().setTimestamp(timestamp).
                            setDescription("Interest rate of the account changed to "
                                    + newInterestRate).build());
                    return;
                }
            }
        }
    }

    /**
     * This method adds interest to a savings account.
     *
     * @param accountIBAN the IBAN of the account
     * @param timestamp   the timestamp of the command
     * @param users       the list of users
     * @param output      the output array
     */
    public void addInterest(final String accountIBAN, final int timestamp,
                            final List<Users> users, final ArrayNode output) {
        for (Users user : users) {
            for (Account account : user.getAccounts()) {
                if (account.getIBAN().equals(accountIBAN)) {
                    if (!account.getAccountType().equals("savings")) {
                        ObjectNode commandNode = output.objectNode();
                        commandNode.put("command", "addInterest");
                        ObjectNode outputNode = commandNode.putObject("output");
                        outputNode.put("timestamp", timestamp);
                        outputNode.put("description", "This is not a savings account");
                        commandNode.put("timestamp", timestamp);
                        output.add(commandNode);
                        return;
                    }
                    double interest = account.getBalance() * account.getInterestRate();
                    account.setBalance(account.getBalance() + interest);
                    account.setHasInterestChanges(true);
                    user.getTransactions().add(new Transactions.Builder().
                            setTimestamp(timestamp).
                            setDescription("Interest rate income").
                            setCurrency(account.getCurrency()).
                            setInterestReceived(interest).build());
                    return;
                }
            }
        }
    }

    public static final int THIS_YEAR = 2025;
    public static final int DRINKING_AGE = 21;
    /**
     * This method withdraws money from a savings account.
     *
     * @param accountIBAN the IBAN of the account
     * @param timestamp   the timestamp of the command
     * @param users       the list of users
     * @param output      the output array
     * @param amount      the amount to be withdrawn
     */
    public void withdrawSavings(final String accountIBAN, final int timestamp,
                                final List<Users> users, final ArrayNode output,
                                final double amount) {
        for (Users user : users) {
            if (THIS_YEAR - user.getBirthYear() < DRINKING_AGE) {
                user.getTransactions().add(new Transactions.Builder().setTimestamp(timestamp).
                        setDescription("You don't have the minimum age required.").build());
                return;
            }
            for (Account account : user.getAccounts()) {
                if (account.getIBAN().equals(accountIBAN)) {
                    for (Account a : user.getAccounts()) {
                        if (a.getAccountType().equals("classic")) {
                            account.setBalance(account.getBalance() - amount);
                            a.setBalance(a.getBalance() + amount);
                            return;
                        }
                    }
                    user.getTransactions().add(new Transactions.Builder().setTimestamp(timestamp).
                            setDescription("You do not have a classic account.").build());
                }
            }
        }
    }

    /**
     * This method upgrades the plan of an account.
     *
     * @param accountIBAN the IBAN of the account
     * @param timestamp   the timestamp of the command
     * @param users       the list of users
     * @param newPlanType the new plan type
     * @param output      the output array
     * @param exchangeRates the list of exchange rates
     */
    public void upgradePlan(final String accountIBAN, final int timestamp,
                            final List<Users> users, final String newPlanType,
                            final ArrayNode output,
                            final List<ExchangeRates> exchangeRates) {
        double fee = 0;
        for (Users user : users) {
            for (Account account : user.getAccounts()) {
                if (account.getIBAN().equals(accountIBAN)) {
                    if ((account.getAccountPlan().equals("standard")
                            || account.getAccountPlan().equals("student"))
                            && newPlanType.equals("silver")) {
                        user.setStrongestPlan("silver");
                        fee = 100;
                    } else if ((account.getAccountPlan().equals("silver"))
                            && newPlanType.equals("gold")) {
                        user.setStrongestPlan("gold");
                        fee = 250;
                    } else if ((account.getAccountPlan().equals("standard")
                            || account.getAccountPlan().equals("student"))
                            && newPlanType.equals("gold")) {
                        user.setStrongestPlan("gold");
                        fee = 350;
                    }
                    if (account.getCurrency() != "RON") {
                        for (ExchangeRates exchangeRate : exchangeRates) {
                            if (exchangeRate.getFrom().equals("RON")
                                    && exchangeRate.getTo().
                                    equals(account.getCurrency())) {
                                fee *= exchangeRate.getRate();
                            }
                        }
                    }
                    account.setBalance(account.getBalance() - fee);
                    for (Account a : user.getAccounts()) {
                        a.setAccountPlan(newPlanType);
                    }
                    user.getTransactions().add(new Transactions.Builder().
                            setTimestamp(timestamp).
                            setAccount(accountIBAN).setDescription("Upgrade plan").
                            setNewPlanType(newPlanType).build());
                    return;
                }
            }
        }
    }

    /**
     * This method withdraws money from an account.
     * @param timestamp   the timestamp of the command
     * @param users       the list of users
     * @param output      the output array
     * @param amount      the amount to be withdrawn
     */
    public void cashWithdrawal(final String email, final int timestamp,
                               final List<Users> users, final ArrayNode output, final double amount,
                               final String card, final List<ExchangeRates> exchangeRates) {
        double newAmount = amount;
        for (Users user : users) {
            if (user.getEmail().equals(email)) {
                for (Account account : user.getAccounts()) {
                    for (Card c : account.getCards()) {
                        if (c.getCardNumber().equals(card)) {
                            if (!account.getCurrency().equals("RON")) {
                                for (ExchangeRates exchangeRate : exchangeRates) {
                                    if (exchangeRate.getFrom().equals("RON")
                                            && exchangeRate.getTo().equals(account.getCurrency())) {
                                        newAmount = amount * exchangeRate.getRate();
                                    }
                                }
                            }
                            newAmount += (newAmount * calculateCommision(account,
                                    amount, account.getCurrency(), exchangeRates));
                            if (account.getBalance() < newAmount) {
                                user.getTransactions().add(new Transactions.Builder().
                                        setTimestamp(timestamp).
                                        setDescription("Insufficient funds").build());
                                return;
                            }
                            account.setBalance(account.getBalance() - newAmount);
                            user.getTransactions().add(new Transactions.Builder().
                                    setTimestamp(timestamp).
                                    setDescription("Cash withdrawal of " + amount).
                                    setAmountPayed(amount).build());
                            return;
                        }
                    }
                }
                ObjectNode commandNode = output.objectNode();
                commandNode.put("command", "cashWithdrawal");
                ObjectNode outputNode = commandNode.putObject("output");
                outputNode.put("timestamp", timestamp);
                outputNode.put("description", "Card not found");
                commandNode.put("timestamp", timestamp);
                output.add(commandNode);
            }
        }
    }

    /**
     * This method adds a new business associate.
     *
     * @param email    the email of the user
     * @param timestamp the timestamp of the command
     * @param users    the list of users
     * @param output   the output array
     * @param iBAN     the IBAN of the account
     * @param role     the role of the business associate
     */
    public void addNewBusinessAssociate(final String email, final int timestamp,
                                        final List<Users> users, final ArrayNode output,
                                        final String iBAN,
                                        final String role) {
        Users targetUser = null;
        Account targetAccount = null;

        for (Users user : users) {
            for (Account account : user.getAccounts()) {
                if (account.getAccountType().equals("business")
                        && account.getIBAN().equals(iBAN)) {
                    targetAccount = account;
                    break;
                }
            }
            if (targetAccount != null) {
                break;
            }
        }

        if (targetAccount != null) {
            for (Users user : users) {
                if (user.getEmail().equals(email)) {
                    targetUser = user;
                    break;
                }
            }
        }

        if (targetUser != null && targetAccount != null) {
            targetUser.setContract(new Worker(targetAccount.getBusiness(), role));
            targetUser.setEmployed(true);
            if (role.equals("manager")) {
                targetAccount.getBusiness().getManagers().add(targetUser);
            } else if (role.equals("employee")) {
                targetAccount.getBusiness().getEmployees().add(targetUser);
            }
            targetUser.getAccounts().add(targetAccount);
        }
    }

    /**
     * This method changes the spending limit of an account.
     * @param timestamp   the timestamp of the command
     * @param users       the list of users
     * @param output      the output array
     */
    public void changeSpendingLimit(final String email, final int timestamp,
                                    final List<Users> users, final ArrayNode output,
                                    final String iBAN, final double limit) {
        for (Users user : users) {
            if (user.getEmail().equals(email)) {
                for (Account account : user.getAccounts()) {
                    if (account.getIBAN().equals(iBAN)
                            && account.getAccountType().equals("business")) {
                        account.getBusiness().setSpendingLimit(limit);
                        return;
                    }
                }
                //todo object
            }
        }
    }


    /**
     * This method changes the deposit limit of an account.
     * @param timestamp   the timestamp of the command
     * @param users       the list of users
     * @param output      the output array
     */
    public void changeDepositLimit(final String email, final int timestamp,
                                   final List<Users> users, final ArrayNode output,
                                   final String iBAN, final double limit) {
        for (Users user : users) {
            if (user.getEmail().equals(email)) {
                for (Account account : user.getAccounts()) {
                    if (account.getIBAN().equals(iBAN)
                            && account.getAccountType().equals("business")) {
                        account.getBusiness().setDepositLimit(limit);
                        return;
                    }
                }
                //todo object
            }
        }
    }
}
