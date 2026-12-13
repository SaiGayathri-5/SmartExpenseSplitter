
package com.expensesplitter.service;

import java.util.ArrayList;
import com.expensesplitter.model.Expense;

public class ExpenseService 
{

    private ArrayList<Expense> expenses = new ArrayList<>();
    
    public ArrayList<Expense> getExpenses() {
        return expenses;
    }


public void addExpense(Expense expense) {

    if (expense.getDescription() == null
            || expense.getDescription().trim().isEmpty()) {

        System.out.println("Expense description cannot be empty.");
        return;
    }

    if (expense.getAmount() <= 0) {

        System.out.println("Expense amount must be greater than zero.");
        return;
    }

    expenses.add(expense);
    System.out.println("Expense added successfully!");
}


public void displayExpenses() 
{

    if (expenses.isEmpty())
    {
        System.out.println("No expenses recorded yet.");
        return;
    }

    for (Expense expense : expenses)
    {

        System.out.println(
            "Expense ID: " + expense.getExpenseId()
            + " | Description: " + expense.getDescription()
            + " | Amount: Rs." + expense.getAmount()
            + " | Paid By: " + expense.getPaidBy().getFriendName()
        );

    }
}

public double calculateTotalExpenses()
{

    double total = 0;

    for (Expense expense : expenses)
    {

        total = total + expense.getAmount();

    }

    return total;
}



}
