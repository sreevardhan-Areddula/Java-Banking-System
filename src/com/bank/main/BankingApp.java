package com.bank.main;

import com.bank.dao.AccountDAO;
import com.bank.dao.AccountDAOImpl;
import com.bank.exception.AccountNotFoundException;
import com.bank.exception.InsufficientFundsException;
import com.bank.exception.InvalidAmountException;
import com.bank.model.Account;
import com.bank.model.Transaction;
import com.bank.service.BankService;

import java.util.List;
import java.util.Scanner;

public class BankingApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BankService bankService = new BankService();
        AccountDAO accountDAO = new AccountDAOImpl();

        while (true) {

            System.out.println("\n========== BANKING SYSTEM ==========");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. Check Balance");
            System.out.println("6. View Statement");
            System.out.println("7. Close Account");
            System.out.println("8. List Accounts");
            System.out.println("9. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            try {

                switch (choice) {

                    case 1:

                        System.out.print("Enter Name: ");
                        sc.nextLine();
                        String name = sc.nextLine();

                        System.out.print("Enter Account Type: ");
                        String type = sc.nextLine();

                        System.out.print("Enter Initial Deposit: ");
                        double deposit = sc.nextDouble();

                        System.out.print("Set PIN: ");
                        String pin = sc.next();

                        Account account =
                                bankService.openAccount(
                                        name,
                                        type,
                                        deposit,
                                        pin);

                        System.out.println(
                                "Account Created Successfully!");
                        System.out.println(account);
                        break;

                    case 2:

                        System.out.print("Enter Account Number: ");
                        int depositAcc = sc.nextInt();

                        System.out.print("Enter Amount: ");
                        double depositAmount = sc.nextDouble();
                        pin = sc.next();
                        bankService.deposit(
                                depositAcc,
                                depositAmount,pin);

                        System.out.println(
                                "Amount Deposited Successfully");
                        break;

                    case 3:

                        System.out.print("Enter Account Number: ");
                        int withdrawAcc = sc.nextInt();

                        System.out.print("Enter Amount: ");
                        double withdrawAmount = sc.nextDouble();

                        System.out.print("Enter PIN: ");
                        String withdrawPin = sc.next();

                        bankService.withdraw(
                                withdrawAcc,
                                withdrawAmount,
                                withdrawPin);

                        System.out.println(
                                "Withdrawal Successful");
                        break;

                    case 4:

                        System.out.print(
                                "Enter Sender Account Number: ");
                        int fromAcc = sc.nextInt();

                        System.out.print(
                                "Enter Receiver Account Number: ");
                        int toAcc = sc.nextInt();

                        System.out.print("Enter Amount: ");
                        double transferAmount = sc.nextDouble();

                        System.out.print("Enter PIN: ");
                        String transferPin = sc.next();

                        bankService.transfer(
                                fromAcc,
                                toAcc,
                                transferAmount,
                                transferPin);

                        System.out.println(
                                "Transfer Successful");
                        break;

                    case 5:

                        System.out.print("Enter Account Number: ");
                        int accNo = sc.nextInt();

                        System.out.print("Enter PIN: ");
                        String created_pin = sc.next();

                        double balance =
                                bankService.checkBalance(accNo, created_pin);

                        System.out.println("Current Balance: ₹" + balance);
                        break;

                    case 6:

                        System.out.print(
                                "Enter Account Number: ");
                        int statementAcc = sc.nextInt();

                        List<Transaction> transactions =
                                bankService.viewStatement(
                                        statementAcc);

                        if (transactions.isEmpty()) {
                            System.out.println(
                                    "No transactions found.");
                        } else {
                            transactions.forEach(
                                    System.out::println);
                        }

                        break;

                    case 7:

                        System.out.print(
                                "Enter Account Number: ");
                        int closeAcc = sc.nextInt();

                        System.out.print("Enter PIN: ");
                        String closePin = sc.next();

                        bankService.closeAccount(
                                closeAcc,
                                closePin);

                        System.out.println(
                                "Account Closed Successfully");
                        break;

                    case 8:

                        List<Account> accounts =
                                accountDAO.getAllAccounts();

                        if (accounts.isEmpty()) {
                            System.out.println(
                                    "No accounts available.");
                        } else {
                            accounts.forEach(
                                    System.out::println);
                        }

                        break;

                    case 9:

                        System.out.println(
                                "Thank you for using Banking System.");
                        sc.close();
                        System.exit(0);

                    default:
                        System.out.println(
                                "Invalid Choice. Try Again.");
                }

            } catch (AccountNotFoundException |
                     InvalidAmountException |
                     InsufficientFundsException e) {

                System.out.println(
                        "Error: " + e.getMessage());

            } catch (Exception e) {

                System.out.println(
                        "Unexpected Error: "
                                + e.getMessage());
            }
        }
    }
}