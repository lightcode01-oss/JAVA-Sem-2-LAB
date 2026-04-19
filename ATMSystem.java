import java.util.*;

public class ATMSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double balance = 10000;

        try {
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Balance: " + balance);
                    break;

                case 2:
                    System.out.print("Enter deposit amount: ");
                    double deposit = sc.nextDouble();
                    balance += deposit;
                    System.out.println("Updated Balance: " + balance);
                    break;

                case 3:
                    System.out.print("Enter withdrawal amount: ");
                    double withdraw = sc.nextDouble();

                    if (withdraw > balance) {
                        throw new ArithmeticException("Insufficient Balance");
                    }

                    balance -= withdraw;
                    System.out.println("Updated Balance: " + balance);
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } catch (InputMismatchException e) {
            System.out.println("Error: Invalid input.");

        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());

        } catch (Exception e) {
            System.out.println("Unexpected Error");

        } finally {
            System.out.println("Thank you for using ATM.");
        }
    }
}