package org.poo.transactions;

import lombok.Data;

import java.util.List;


@Data
public final class Transactions {
    private final String description;
    private final double amount;
    private final String type;
    private final int timestamp;
    private final String command;
    private final String transferType;
    private final String recieverIBAN;
    private final String senderIBAN;
    private final String currency;
    private final String commerciant;
    private final String cardHodler;
    private final String cardNumber;
    private final String account;
    private final double amountPayed;
    private final List<String> iBANs;
    private final String splitDescription;
    private final String error;
    private final String newPlanType;
    private final double interestReceived;
    private final List<Double> amountForUsers;
    private final String splitPaymentType;
    private final double amountPayedSplit;
    private final double amountDeposited;
    private final String email;

    private Transactions(final Builder builder) {
        this.description = builder.description;
        this.amount = builder.amount;
        this.type = builder.type;
        this.timestamp = builder.timestamp;
        this.command = builder.command;
        this.transferType = builder.transferType;
        this.recieverIBAN = builder.recieverIBAN;
        this.senderIBAN = builder.senderIBAN;
        this.currency = builder.currency;
        this.commerciant = builder.commerciant;
        this.cardHodler = builder.cardHodler;
        this.cardNumber = builder.cardNumber;
        this.account = builder.account;
        this.amountPayed = builder.amountPayed;
        this.iBANs = builder.iBANs;
        this.splitDescription = builder.splitDescription;
        this.error = builder.error;
        this.newPlanType = builder.newPlanType;
        this.interestReceived = builder.interestReceived;
        this.amountForUsers = builder.amountForUsers;
        this.splitPaymentType = builder.splitPaymentType;
        this.amountPayedSplit = builder.amountPayedSplit;
        this.amountDeposited = builder.amountDeposited;
        this.email = builder.email;
    }

    public static final class Builder {
        private String description;
        private double amount;
        private String type;
        private int timestamp;
        private String command;
        private String transferType;
        private String recieverIBAN;
        private String senderIBAN;
        private String currency;
        private String commerciant;
        private String cardHodler;
        private String cardNumber;
        private String account;
        private double amountPayed;
        private List<String> iBANs;
        private String splitDescription;
        private String error;
        private String newPlanType;
        private double interestReceived;
        private List<Double> amountForUsers;
        private String splitPaymentType;
        private double amountPayedSplit;
        private double amountDeposited;
        private String email;

        /**
         * Builder class for constructing `Transactions` objects.
         */
        public Builder setDescription(final String descriptionNeeded) {
            this.description = descriptionNeeded;
            return this;
        }

        /**
         * Builder class for constructing `Transactions` objects.
         */
        public Builder setAmount(final double amountNeeded) {
            this.amount = amountNeeded;
            return this;
        }

        /**
         * Builder class for constructing `Transactions` objects.
         */
        public Builder setType(final String typeNeeded) {
            this.type = typeNeeded;
            return this;
        }

        /**
         * Builder class for constructing `Transactions` objects.
         */
        public Builder setTimestamp(final int timestampNeeded) {
            this.timestamp = timestampNeeded;
            return this;
        }

        /**
         * Builder class for constructing `Transactions` objects.
         */
        public Builder setCommand(final String commandNeeded) {
            this.command = commandNeeded;
            return this;
        }

        /**
         * Builder class for constructing `Transactions` objects.
         */
        public Builder setTransferType(final String transferTypeNeeded) {
            this.transferType = transferTypeNeeded;
            return this;
        }

        /**
         * Builder class for constructing `Transactions` objects.
         */
        public Builder setRecieverIBAN(final String recieverIBANNeeded) {
            this.recieverIBAN = recieverIBANNeeded;
            return this;
        }

        /**
         * Builder class for constructing `Transactions` objects.
         */
        public Builder setSenderIBAN(final String senderIBANNeeded) {
            this.senderIBAN = senderIBANNeeded;
            return this;
        }

        /**
         * Builder class for constructing `Transactions` objects.
         */
        public Builder setCurrency(final String currencyNeeded) {
            this.currency = currencyNeeded;
            return this;
        }

        /**
         * Builder class for constructing `Transactions` objects.
         */
        public Builder setCommerciant(final String commerciantNeeded) {
            this.commerciant = commerciantNeeded;
            return this;
        }

        /**
         * Builder class for constructing `Transactions` objects.
         */
        public Builder setCardHodler(final String cardHodlerNeeded) {
            this.cardHodler = cardHodlerNeeded;
            return this;
        }

        /**
         * Builder class for constructing `Transactions` objects.
         */
        public Builder setCardNumber(final String cardNumberNeeded) {
            this.cardNumber = cardNumberNeeded;
            return this;
        }

        /**
         * Builder class for constructing `Transactions` objects.
         */
        public Builder setAccount(final String accountNeeded) {
            this.account = accountNeeded;
            return this;
        }

        /**
         * Builder class for constructing `Transactions` objects.
         */
        public Builder setAmountPayed(final double amountPayedNeeded) {
            this.amountPayed = amountPayedNeeded;
            return this;
        }

        /**
         * Builder class for constructing `Transactions` objects.
         */
        public Builder setIBANs(final List<String> iBANsNeeded) {
            this.iBANs = iBANsNeeded;
            return this;
        }

        /**
         * Builder class for constructing `Transactions` objects.
         */
        public Builder setSplitDescription(final String splitDescriptionNeeded) {
            this.splitDescription = splitDescriptionNeeded;
            return this;
        }

        /**
         * Builder class for constructing `Transactions` objects.
         */
        public Builder setError(final String errorNeeded) {
            this.error = errorNeeded;
            return this;
        }

        /**
         * Builder class for constructing `Transactions` objects.
         */
        public Builder setNewPlanType(final String newPlanTypeNeeded) {
            this.newPlanType = newPlanTypeNeeded;
            return this;
        }

        /**
         * Builder class for constructing `Transactions` objects.
         */
        public Builder setInterestReceived(final double interestReceivedNeeded) {
            this.interestReceived = interestReceivedNeeded;
            return this;
        }

        /**
         * Builder class for constructing `Transactions` objects.
         */
        public Builder setAmountForUsers(final List<Double> amountForUsersNeeded) {
            this.amountForUsers = amountForUsersNeeded;
            return this;
        }

        /**
         * Builder class for constructing `Transactions` objects.
         */
        public Builder setSplitPaymentType(final String splitPaymentTypeNeeded) {
            this.splitPaymentType = splitPaymentTypeNeeded;
            return this;
        }

        /**
         * Builder class for constructing `Transactions` objects.
         */
        public Builder setAmountDeposited(final double amountDepositedNeeded) {
            this.amountDeposited = amountDepositedNeeded;
            return this;
        }

        /**
         * Builder class for constructing `Transactions` objects.
         */
        public Builder setEmail(final String emailNeeded) {
            this.email = emailNeeded;
            return this;
        }

        /**
         * Builder class for constructing `Transactions` objects.
         */
        public Transactions build() {
            return new Transactions(this);
        }

        /**
         * Builder class for constructing `Transactions` objects.
         */
        public Builder setAmountPayedSplit(final double amountPayedSplitNeeded) {
            this.amountPayedSplit = amountPayedSplitNeeded;
            return this;
        }
    }
}
