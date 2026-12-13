
package com.expensesplitter.main;

import java.util.Scanner;

import com.expensesplitter.model.Friend;
import com.expensesplitter.model.Expense;

import com.expensesplitter.service.FriendService;
import com.expensesplitter.service.ExpenseService;
import com.expensesplitter.service.BalanceService;
import com.expensesplitter.service.SettlementService;

public class Main {

    public static void main(String[] args)
    {

        Scanner sc = new Scanner(System.in);

        FriendService friendService = new FriendService();
        ExpenseService expenseService = new ExpenseService();
        BalanceService balanceService = new BalanceService();
        SettlementService settlementService = new SettlementService();
        
        int friendIdCounter = 1;
        int expenseIdCounter = 101;

        int choice;

        do {

            System.out.println("\n===== SMART EXPENSE SPLITTER =====");
            System.out.println("1. Add Friend");
            System.out.println("2. Display Friends");
            System.out.println("3. Search Friend by Name");
            System.out.println("4. Add Expense");
            System.out.println("5. Display Expenses");
            System.out.println("6. Calculate Total Expenses");
            System.out.println("7. View Friend Balances");
            System.out.println("8. View Settlements");
            System.out.println("9. Exit");

            System.out.print("Enter your choice: ");
            choice = getIntegerInput(sc);

            switch (choice) {


case 1:
    System.out.print("Enter friend name: ");
    String name = sc.nextLine();

    int previousFriendCount = friendService.getFriends().size();

    Friend friend = new Friend(friendIdCounter, name);

    friendService.addFriend(friend);

    if (friendService.getFriends().size() > previousFriendCount) {
        friendIdCounter++;
    }
    break;


                case 2:
                    friendService.displayFriends();
                    break;

                case 3:
                    System.out.print("Enter friend name to search: ");
                    String searchName = sc.nextLine();

                    Friend foundFriend =
                        friendService.findFriendByName(searchName);

                    if (foundFriend != null) {
                        System.out.println(
                            "Friend found: "
                            + foundFriend.getFriendName()
                        );
                    } else {
                        System.out.println("Friend not found.");
                    }
                    break;

                case 4:
                    if (friendService.getFriends().isEmpty()) {
                        System.out.println("Please add friends first.");
                        break;
                    }

                    System.out.print("Enter expense description: ");
                    String description = sc.nextLine();

                    System.out.print("Enter expense amount: ");
                    double amount = getDoubleInput(sc);

                    System.out.print("Who paid? Enter friend name: ");
                    String payerName = sc.nextLine();

                    Friend payer =
                        friendService.findFriendByName(payerName);


if (payer != null && amount > 0) {

    Expense expense = new Expense(
        expenseIdCounter,
        description,
        amount,
        payer
    );

    int previousExpenseCount =
        expenseService.getExpenses().size();

    expenseService.addExpense(expense);

    if (expenseService.getExpenses().size() > previousExpenseCount) {
        expenseIdCounter++;
    }

} else {
    System.out.println("Invalid friend name or expense amount.");
}

                    break;

                case 5:
                    expenseService.displayExpenses();
                    break;

                case 6:
                    System.out.println(
                        "Total Expenses: Rs."
                        + expenseService.calculateTotalExpenses()
                    );
                    break;

                case 7:
                    balanceService.calculateBalances(
                        friendService.getFriends(),
                        expenseService.getExpenses()
                    );
                    break;

                case 8:
                    settlementService.calculateSettlements(
                        friendService.getFriends(),
                        expenseService.getExpenses()
                    );
                    break;

                case 9:
                    System.out.println("Thank you for using Smart Expense Splitter!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 9);

        sc.close();
    }

public static int getIntegerInput(Scanner sc)
{

    while (true) {

        try {
            return Integer.parseInt(sc.nextLine());

        } catch (NumberFormatException e) {
            System.out.print("Please enter a valid number: ");
        }
    }
}

public static double getDoubleInput(Scanner sc) {

    while (true) {

        try {
            return Double.parseDouble(sc.nextLine());

        } catch (NumberFormatException e) {
            System.out.print("Please enter a valid amount: ");
        }
    }
}


}
