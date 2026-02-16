package org.poo.users;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.poo.account.Account;
import org.poo.alias.Alias;
import org.poo.fileio.UserInput;
import org.poo.transactions.Transactions;
import org.poo.worker.Worker;

import java.util.ArrayList;

@Data
@NoArgsConstructor

public final class Users {
    private static final int YEAR_SUBSTRING_LENGTH = 4;
    private String firstName;
    private String lastName;
    private String email;
    private String birthDate;
    private String occupation;
    private ArrayList<Account> accounts = new ArrayList<>();
    private ArrayList<Transactions> transactions = new ArrayList<>();
    private ArrayList<Alias> aliases = new ArrayList<>();
    private String strongestPlan;
    private boolean isEmployed = false;
    private Worker contract;

    public Users(final UserInput userInput) {
        this.firstName = userInput.getFirstName();
        this.lastName = userInput.getLastName();
        this.email = userInput.getEmail();
        this.birthDate = userInput.getBirthDate();
        this.occupation = userInput.getOccupation();
        if (occupation.equals("student")) {
            this.strongestPlan = "student";
        } else {
            this.strongestPlan = "standard";
        }
    }

    public int getBirthYear() {
        return Integer.parseInt(birthDate.substring(
                0, YEAR_SUBSTRING_LENGTH));
    }

}
