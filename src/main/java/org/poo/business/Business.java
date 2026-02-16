package org.poo.business;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.poo.users.Users;

import java.util.ArrayList;

@Data
@NoArgsConstructor
public class Business {
    private Users owner;
    private ArrayList<Users> managers = new ArrayList<>();
    private ArrayList<Users> employees = new ArrayList<>();
    private double depositLimit;
    private double spendingLimit;
    private double totalSpent;
    private double totalDeposited;

}
