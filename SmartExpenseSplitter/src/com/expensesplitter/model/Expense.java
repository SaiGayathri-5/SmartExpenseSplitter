
package com.expensesplitter.model;

public class Expense 
{

    private int expenseId;
    private String description;
    private double amount;
    private Friend paidBy;
    

public Expense(int expenseId, String description, double amount, Friend paidBy)
{

    this.expenseId = expenseId;
    this.description = description;
    this.amount = amount;
    this.paidBy = paidBy;

}

public int getExpenseId() {
    return expenseId;
}

public void setExpenseId(int expenseId) {
    this.expenseId = expenseId;
}

public String getDescription() {
    return description;
}

public void setDescription(String description) {
    this.description = description;
}

public double getAmount() {
    return amount;
}

public void setAmount(double amount) {
    this.amount = amount;
}

public Friend getPaidBy() {
    return paidBy;
}

public void setPaidBy(Friend paidBy) {
    this.paidBy = paidBy;
}

}
