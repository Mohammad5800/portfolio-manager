package com.pluralsight;

import com.pluralsight.finance.*;

import java.math.BigDecimal;

public class FinanceApplication {

    public static void main(String[] args) {

        Portfolio portfolio = new Portfolio("My Portfolio", "Mohammad");

        BankAccount bankAccount =
                new BankAccount(123, "Pam",
                        new BigDecimal("12500"));

        CreditCard creditCard =
                new CreditCard("Visa",
                        "1111-2222",
                        new BigDecimal("2000"));

        House house =
                new House("Family House",
                        2010,
                        2500,
                        4);

        Gold gold =
                new Gold("Gold Bar",
                        10);

        Jewelry jewelry =
                new Jewelry("Diamond Ring",
                        2);

        portfolio.add(bankAccount);
        portfolio.add(creditCard);
        portfolio.add(house);
        portfolio.add(gold);
        portfolio.add(jewelry);

        System.out.println("Total Value: " + portfolio.getValue());
        System.out.println("Most Valuable: "
                + portfolio.getMostValuable().getClass().getSimpleName());
        System.out.println("Least Valuable: "
                + portfolio.getLeastValuable().getClass().getSimpleName());
    }
}