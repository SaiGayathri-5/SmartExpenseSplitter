
package com.expensesplitter.service;

import java.util.ArrayList;
import com.expensesplitter.model.Friend;
import com.expensesplitter.model.Expense;

public class BalanceService {

    public void calculateBalances(
            ArrayList<Friend> friends,
            ArrayList<Expense> expenses) {


    	// Calculate total expenses
    	double totalExpenses = 0;

    	for (Expense expense : expenses) {
    	    totalExpenses += expense.getAmount();
    	}

    	// Calculate equal share
    	double equalShare = totalExpenses / friends.size();

    	System.out.println("\n--- FRIEND BALANCES ---");

    	for (Friend friend : friends) {

    	    double paidAmount = 0;

    	    // Calculate how much this friend paid
    	    for (Expense expense : expenses) {

    	        if (expense.getPaidBy().getFriendId() == friend.getFriendId()) {
    	            paidAmount += expense.getAmount();
    	        }
    	    }

    	    // Calculate balance
    	    double balance = paidAmount - equalShare;

    	    System.out.println(
    	        friend.getFriendName()
    	        + " | Paid: Rs." + paidAmount
    	        + " | Share: Rs." + equalShare
    	        + " | Balance: Rs." + balance
    	    );
    	}


    }
}
