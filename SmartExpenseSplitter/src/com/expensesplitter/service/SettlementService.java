
package com.expensesplitter.service;

import java.util.ArrayList;

import com.expensesplitter.model.Friend;
import com.expensesplitter.model.Expense;

public class SettlementService {

    public void calculateSettlements(
            ArrayList<Friend> friends,
            ArrayList<Expense> expenses) {

        if (friends.isEmpty()) {
            System.out.println("No friends available.");
            return;
        }

        if (expenses.isEmpty()) {
            System.out.println("No expenses to settle.");
            return;
        }

        double totalExpenses = 0;

        // Calculate total expenses
        for (Expense expense : expenses) {
            totalExpenses += expense.getAmount();
        }

        // Calculate each friend's equal share
        double equalShare = totalExpenses / friends.size();

        // Store each friend's balance
        double[] balances = new double[friends.size()];

        for (int i = 0; i < friends.size(); i++) {

            Friend friend = friends.get(i);

            double paidAmount = 0;

            for (Expense expense : expenses) {

                if (expense.getPaidBy().getFriendId()
                        == friend.getFriendId()) {

                    paidAmount += expense.getAmount();
                }
            }

            balances[i] = paidAmount - equalShare;
        }

        System.out.println("\n--- FINAL SETTLEMENT ---");

        boolean settlementFound = false;

        // Find friends who need to pay
        for (int i = 0; i < friends.size(); i++) {

            if (balances[i] < -0.01) {

                // Find friends who should receive money
                for (int j = 0; j < friends.size(); j++) {

                    if (balances[j] > 0.01) {

                        double amount = Math.min(
                            -balances[i],
                            balances[j]
                        );

                        System.out.println(
                            friends.get(i).getFriendName()
                            + " pays Rs." + amount
                            + " to "
                            + friends.get(j).getFriendName()
                        );

                        balances[i] += amount;
                        balances[j] -= amount;

                        settlementFound = true;
                    }
                }
            }
        }

        if (!settlementFound) {
            System.out.println("No settlement required.");
        }
    }
}
