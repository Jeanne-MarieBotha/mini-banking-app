import javax.swing.*;
import java.util.Scanner;

public class Main {

   static Scanner scanner = new Scanner(System.in);


    public static void main(String[] args) {


        double balance = 0;
        boolean isRunning = true;
        int choice;

        while (isRunning) {
            System.out.println("****************");
            System.out.println("Banking Program");
            System.out.println("****************");
            System.out.println("1. Show balance");
            System.out.println("2. Make deposit");
            System.out.println("3. Make withdrawal");
            System.out.println("4. EXIT");
            System.out.println("****************");

            System.out.print("Enter your choice (1-4)");
            choice = scanner.nextInt();

            switch (choice) {
                case 1 -> showBalance(balance);
                case 2 -> balance = balance + deposit();
                case 3 -> balance = balance - withdraw(balance);
                case 4 -> isRunning = false;
                default -> System.out.println("INVALID CHOICE");
            }


        }

        System.out.println("***************************");
        System.out.println("Thank you! have a nice day");
        System.out.println("***************************");





        scanner.close();
    }

    static void showBalance(double balance) {
        System.out.println("****************");
        System.out.printf("$%.2f\n", balance);
    }
    static double deposit() {
        double amount;
        System.out.print( "Enter an amount to be deposited: ");
        amount = scanner.nextDouble();

        if(amount < 0){
            System.out.println("Amount cannot be negative");
        } else {
            return amount;
        }


        return amount;
    }
    static double withdraw(double balance) {

        double amount;

        System.out.print("Enter amount to be withdrawn: ");
        amount = scanner.nextDouble();

        if(amount > balance) {
            System.out.println("You cannot withdraw that");
        } else if(amount < 0 ){
            System.out.println("Amount cant be negative");
        }else {
            return amount;
        }

        return 0;
    }
}