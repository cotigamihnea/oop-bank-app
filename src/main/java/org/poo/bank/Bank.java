package org.poo.bank;

import com.fasterxml.jackson.databind.node.ArrayNode;
import org.poo.bankInput.BankInput;
import org.poo.commands.*;
import org.poo.commerciants.Commerciants;
import org.poo.exchangeRates.ExchangeRates;
import org.poo.invoker.Invoker;
import org.poo.splitPaymentDetails.SplitPaymentDetails;
import org.poo.users.Users;
import org.poo.utils.Utils;

import java.util.ArrayList;
import java.util.List;

public final class Bank {
    private void generateMissingExchangeRates(final List<ExchangeRates> exchangeRates) {
        List<String> currencies = new ArrayList<>();
        for (ExchangeRates rate : exchangeRates) {
            if (!currencies.contains(rate.getFrom())) {
                currencies.add(rate.getFrom());
            }
            if (!currencies.contains(rate.getTo())) {
                currencies.add(rate.getTo());
            }
        }
        for (String from : currencies) {
            for (String to : currencies) {
                if (!from.equals(to) && !hasDirectExchangeRate(exchangeRates, from, to)) {
                    double rate = calculateExchangeRate(exchangeRates, from, to);
                    if (rate > 0) {
                        exchangeRates.add(new ExchangeRates(from, to, rate));
                    }
                }
            }
        }
    }

    private double calculateExchangeRate(final List<ExchangeRates> exchangeRates, final String from,
                                         final String to) {
        if (from.equals(to)) {
            return 1;
        }
        for (ExchangeRates exchangeRate : exchangeRates) {
            if (exchangeRate.getFrom().equals(from) && exchangeRate.getTo().equals(to)) {
                return exchangeRate.getRate();
            }
        }
        for (ExchangeRates exchangeRate : exchangeRates) {
            if (exchangeRate.getFrom().equals(from)) {
                double rate = exchangeRate.getRate() * calculateExchangeRate(exchangeRates,
                        exchangeRate.getTo(), to);
                if (rate > 0) {
                    return rate;
                }
            }
            if (exchangeRate.getTo().equals(from)) {
                double rate = calculateExchangeRate(exchangeRates, exchangeRate.getFrom(), to)
                        / exchangeRate.getRate();
                if (rate > 0) {
                    return rate;
                }
            }
        }
        return -1;
    }

    private boolean hasDirectExchangeRate(final List<ExchangeRates> exchangeRates,
                                          final String from, final String to) {
        for (ExchangeRates rate : exchangeRates) {
            if (rate.getFrom().equals(from) && rate.getTo().equals(to)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Executes the bank operations based on the provided input data and generates the output.
     *
     * @param bankInput the input data for the bank operations
     * @param output    the output array node to store the results of the operations
     */

    public void runTheBank(final BankInput bankInput, final ArrayNode output) {
        List<Users> users = new ArrayList<>();
        for (int i = 0; i < bankInput.getObjectInput().getUsers().length; i++) {
            users.add(new Users(bankInput.getObjectInput().getUsers()[i]));
        }
        List<Commerciants> commerciants = new ArrayList<>();
        for (int i = 0; i < bankInput.getObjectInput().getCommerciants().length; i++) {
            commerciants.add(new Commerciants(bankInput.getObjectInput().getCommerciants()[i]));
        }
        List<ExchangeRates> exchangeRates = new ArrayList<>();
        for (int i = 0; i < bankInput.getObjectInput().getExchangeRates().length; i++) {
            exchangeRates.add(new ExchangeRates(bankInput.getObjectInput().getExchangeRates()[i]));
        }
        generateMissingExchangeRates(exchangeRates);

        List<List<SplitPaymentDetails>> splitPayments = new ArrayList<>();
        List<Double> amounts = new ArrayList<>();
        Receiver receiver = new Receiver();
        Invoker invoker = new Invoker();
        String email = "";
        String currency = "";
        String accountType = "";
        String account = "";
        String cardNumber = "";
        String description = "";
        String merchant = "";
        String senderIBAN = "";
        String receiverIBAN = "";
        String alias = "";
        String newPlanType = "";
        String type = "";
        String role = "";
        int timestamp = 0;
        int startTimestamp = 0;
        int endTimestamp = 0;
        boolean isOneTime = false;
        double amount = 0;
        double minimumBalance = 0;
        double interestRate = 0;
        for (int i = 0; i < bankInput.getObjectInput().getCommands().length; i++) {
            String commandType = bankInput.getObjectInput().getCommands()[i].getCommand();
            switch (commandType) {
                case "printUsers":
                    timestamp = bankInput.getObjectInput().getCommands()[i].getTimestamp();
                    invoker.addCommand(new PrintUsersCommand(receiver, users, timestamp));
                    break;

                case "printTransactions":
                    email = bankInput.getObjectInput().getCommands()[i].getEmail();
                    timestamp = bankInput.getObjectInput().getCommands()[i].getTimestamp();
                    invoker.addCommand(new PrintTransactions(receiver, users, timestamp, email));
                    break;

                case "addAccount":
                    email = bankInput.getObjectInput().getCommands()[i].getEmail();
                    currency = bankInput.getObjectInput().getCommands()[i].getCurrency();
                    accountType = bankInput.getObjectInput().getCommands()[i].getAccountType();
                    timestamp = bankInput.getObjectInput().getCommands()[i].getTimestamp();
                    interestRate = bankInput.getObjectInput().getCommands()[i].getInterestRate();
                    invoker.addCommand(new AddAccountCommand(
                            receiver, users, email, currency, accountType,
                            timestamp, interestRate, exchangeRates));
                    break;

                case "createCard", "createOneTimeCard":
                    isOneTime = false;
                    email = bankInput.getObjectInput().getCommands()[i].getEmail();
                    account = bankInput.getObjectInput().getCommands()[i].getAccount();
                    timestamp = bankInput.getObjectInput().getCommands()[i].getTimestamp();
                    if (commandType.equals("createOneTimeCard")) {
                        isOneTime = true;
                    }
                    invoker.addCommand(new AddCardCommand(receiver, users,
                            email, account, timestamp, isOneTime));
                    break;

                case "addFunds":
                    account = bankInput.getObjectInput().getCommands()[i].getAccount();
                    amount = bankInput.getObjectInput().getCommands()[i].getAmount();
                    timestamp = bankInput.getObjectInput().getCommands()[i].getTimestamp();
                    email = bankInput.getObjectInput().getCommands()[i].getEmail();
                    invoker.addCommand(new AddFundsCommand(receiver, users, email, account,
                            amount, timestamp));
                    break;

                case "deleteAccount":
                    email = bankInput.getObjectInput().getCommands()[i].getEmail();
                    account = bankInput.getObjectInput().getCommands()[i].getAccount();
                    timestamp = bankInput.getObjectInput().getCommands()[i].getTimestamp();
                    invoker.addCommand(new DeleteAccount(receiver, users,
                            email, account, timestamp));
                    break;

                case "deleteCard":
                    email = bankInput.getObjectInput().getCommands()[i].getEmail();
                    cardNumber = bankInput.getObjectInput().getCommands()[i].getCardNumber();
                    timestamp = bankInput.getObjectInput().getCommands()[i].getTimestamp();
                    invoker.addCommand(new DeleteCard(receiver, users,
                            email, cardNumber, timestamp));
                    break;

                case "payOnline":
                    cardNumber = bankInput.getObjectInput().getCommands()[i].getCardNumber();
                    amount = bankInput.getObjectInput().getCommands()[i].getAmount();
                    currency = bankInput.getObjectInput().getCommands()[i].getCurrency();
                    timestamp = bankInput.getObjectInput().getCommands()[i].getTimestamp();
                    email = bankInput.getObjectInput().getCommands()[i].getEmail();
                    description = bankInput.getObjectInput().getCommands()[i].getDescription();
                    merchant = bankInput.getObjectInput().getCommands()[i].getCommerciant();
                    invoker.addCommand(new PayOnline(receiver, cardNumber, amount, currency,
                            timestamp, email, description, merchant, users,
                            exchangeRates, commerciants));
                    break;

                case "sendMoney":
                    email = bankInput.getObjectInput().getCommands()[i].getEmail();
                    senderIBAN = bankInput.getObjectInput().getCommands()[i].getAccount();
                    receiverIBAN = bankInput.getObjectInput().getCommands()[i].getReceiver();
                    amount = bankInput.getObjectInput().getCommands()[i].getAmount();
                    currency = bankInput.getObjectInput().getCommands()[i].getCurrency();
                    description = bankInput.getObjectInput().getCommands()[i].getDescription();
                    timestamp = bankInput.getObjectInput().getCommands()[i].getTimestamp();
                    invoker.addCommand(new SendMoney(receiver, exchangeRates,
                            users, email, senderIBAN, receiverIBAN,
                            amount, currency, description, timestamp));
                    break;

                case "setAlias":
                    email = bankInput.getObjectInput().getCommands()[i].getEmail();
                    account = bankInput.getObjectInput().getCommands()[i].getAccount();
                    alias = bankInput.getObjectInput().getCommands()[i].getAlias();
                    timestamp = bankInput.getObjectInput().getCommands()[i].getTimestamp();
                    invoker.addCommand(new AddAlias(receiver,
                            users, alias, account, timestamp, email));
                    break;

                case "checkCardStatus":
                    cardNumber = bankInput.getObjectInput().getCommands()[i].getCardNumber();
                    email = bankInput.getObjectInput().getCommands()[i].getEmail();
                    timestamp = bankInput.getObjectInput().getCommands()[i].getTimestamp();
                    invoker.addCommand(new CheckCardStatus(receiver,
                            cardNumber, email, users, timestamp));
                    break;

                case "setMinimumBalance":
                    email = bankInput.getObjectInput().getCommands()[i].getEmail();
                    minimumBalance = bankInput.getObjectInput().getCommands()[i].getAmount();
                    account = bankInput.getObjectInput().getCommands()[i].getAccount();
                    timestamp = bankInput.getObjectInput().getCommands()[i].getTimestamp();
                    invoker.addCommand(new SetMinimumBalance(receiver, minimumBalance,
                            email, timestamp, users, account));
                    break;

                case "splitPayment":
                    amount = bankInput.getObjectInput().getCommands()[i].getAmount();
                    currency = bankInput.getObjectInput().getCommands()[i].getCurrency();
                    description = bankInput.getObjectInput().getCommands()[i].getDescription();
                    List<String> iBANs = bankInput.getObjectInput().getCommands()[i].getAccounts();
                    type = bankInput.getObjectInput().getCommands()[i].getSplitPaymentType();
                    amounts = bankInput.getObjectInput().getCommands()[i].getAmountForUsers();
                    timestamp = bankInput.getObjectInput().getCommands()[i].getTimestamp();
                    invoker.addCommand(new SplitPayment(receiver, exchangeRates, users, amount,
                            currency, description, iBANs, timestamp, type, amounts, splitPayments));
                    break;

                case "acceptSplitPayment":
                    email = bankInput.getObjectInput().getCommands()[i].getEmail();
                    timestamp = bankInput.getObjectInput().getCommands()[i].getTimestamp();
                    type = bankInput.getObjectInput().getCommands()[i].getSplitPaymentType();
                    invoker.addCommand(new AcceptSplitPayment(receiver, email, timestamp,
                            exchangeRates, splitPayments, users, type));
                    break;

                case "report":
                    email = bankInput.getObjectInput().getCommands()[i].getEmail();
                    account = bankInput.getObjectInput().getCommands()[i].getAccount();
                    timestamp = bankInput.getObjectInput().getCommands()[i].getTimestamp();
                    startTimestamp = bankInput.getObjectInput().getCommands()[i].
                            getStartTimestamp();
                    endTimestamp = bankInput.getObjectInput().getCommands()[i].getEndTimestamp();
                    invoker.addCommand(new PrintReport(receiver, users, timestamp, email,
                            account, startTimestamp, endTimestamp));
                    break;

                case "spendingsReport":
                    email = bankInput.getObjectInput().getCommands()[i].getEmail();
                    account = bankInput.getObjectInput().getCommands()[i].getAccount();
                    timestamp = bankInput.getObjectInput().getCommands()[i].getTimestamp();
                    startTimestamp = bankInput.getObjectInput().getCommands()[i].
                            getStartTimestamp();
                    endTimestamp = bankInput.getObjectInput().getCommands()[i].getEndTimestamp();
                    invoker.addCommand(new PrintSpendingReport(receiver, users, timestamp,
                            email, account, startTimestamp, endTimestamp));
                    break;

                case "changeInterestRate":
                    email = bankInput.getObjectInput().getCommands()[i].getEmail();
                    account = bankInput.getObjectInput().getCommands()[i].getAccount();
                    timestamp = bankInput.getObjectInput().getCommands()[i].getTimestamp();
                    interestRate = bankInput.getObjectInput().getCommands()[i].getInterestRate();
                    invoker.addCommand(new ChangeInterestRate(receiver, users, email, account,
                            timestamp, interestRate));
                    break;

                case "addInterest":
                    account = bankInput.getObjectInput().getCommands()[i].getAccount();
                    timestamp = bankInput.getObjectInput().getCommands()[i].getTimestamp();
                    invoker.addCommand(new AddInterest(receiver, account, timestamp, users));
                    break;

                case "upgradePlan":
                    account = bankInput.getObjectInput().getCommands()[i].getAccount();
                    timestamp = bankInput.getObjectInput().getCommands()[i].getTimestamp();
                    newPlanType = bankInput.getObjectInput().getCommands()[i].getNewPlanType();
                    invoker.addCommand(new UpgradePlan(receiver, timestamp, users, account,
                            newPlanType, exchangeRates));

                case "withdrawSavings":
                    account = bankInput.getObjectInput().getCommands()[i].getAccount();
                    amount = bankInput.getObjectInput().getCommands()[i].getAmount();
                    timestamp = bankInput.getObjectInput().getCommands()[i].getTimestamp();
                    currency = bankInput.getObjectInput().getCommands()[i].getCurrency();
                    invoker.addCommand(new WithdrawSavings(receiver, timestamp, users,
                            account, amount));

                case "cashWithdrawal":
                    email = bankInput.getObjectInput().getCommands()[i].getEmail();
                    timestamp = bankInput.getObjectInput().getCommands()[i].getTimestamp();
                    amount = bankInput.getObjectInput().getCommands()[i].getAmount();
                    cardNumber = bankInput.getObjectInput().getCommands()[i].getCardNumber();
                    invoker.addCommand(new CashWithdrawal(receiver, timestamp, users,
                            email, amount, cardNumber, exchangeRates));
                    break;

                case "addNewBusinessAssociate":
                    email = bankInput.getObjectInput().getCommands()[i].getEmail();
                    account = bankInput.getObjectInput().getCommands()[i].getAccount();
                    role = bankInput.getObjectInput().getCommands()[i].getRole();
                    timestamp = bankInput.getObjectInput().getCommands()[i].getTimestamp();
                    invoker.addCommand(new AddNewBusinessAssociate(receiver, account,
                            role, email, timestamp, users));
                    break;

                case "changeDepositLimit":
                    email = bankInput.getObjectInput().getCommands()[i].getEmail();
                    account = bankInput.getObjectInput().getCommands()[i].getAccount();
                    amount = bankInput.getObjectInput().getCommands()[i].getAmount();
                    timestamp = bankInput.getObjectInput().getCommands()[i].getTimestamp();
                    invoker.addCommand(new ChangeDepositLimit(receiver, users, email,
                            account, amount, timestamp));
                    break;

                case "changeSpendingLimit":
                    email = bankInput.getObjectInput().getCommands()[i].getEmail();
                    account = bankInput.getObjectInput().getCommands()[i].getAccount();
                    amount = bankInput.getObjectInput().getCommands()[i].getAmount();
                    timestamp = bankInput.getObjectInput().getCommands()[i].getTimestamp();
                    invoker.addCommand(new ChangeSpendingLimit(receiver, users, email,
                            account, amount, timestamp));
                    break;

                case "businessReport":
                    startTimestamp = bankInput.getObjectInput().getCommands()[i].
                            getStartTimestamp();
                    endTimestamp = bankInput.getObjectInput().getCommands()[i].
                            getEndTimestamp();
                    account = bankInput.getObjectInput().getCommands()[i].getAccount();
                    timestamp = bankInput.getObjectInput().getCommands()[i].getTimestamp();
                    type = bankInput.getObjectInput().getCommands()[i].getType();
                    invoker.addCommand(new BusinessReport(receiver, type, startTimestamp,
                            endTimestamp, account, timestamp, users));
                    break;

                default:
                    break;

            }
            Utils.resetRandom();
        }
        invoker.executeCommands(bankInput, output);
    }
}
