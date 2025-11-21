import java.util.Scanner;

public class Bank {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        double balance = 100;
        boolean isRunning = true;
        int choice;

        while (isRunning) {
            System.out.println("-----------------");
            System.out.println("BANKING PROGRAM");
            System.out.println("-----------------");
            System.out.println("1. Show Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Cash");
            System.out.println("4. EXIT");
            System.out.println("-----------------");

            System.out.print("Enter your choice (1-4): ");
            choice = scanner.nextInt();

            //gives result based on user input
            switch (choice) {
                case 1 -> showBalance(balance) ;
                case 2 -> balance += deposit();//balance = balance + deposit()
                case 3 -> balance -= withdraw(balance);
                case 4 -> isRunning = false;
                default -> System.out.println("INVALID CHOICE");
            }

        }

        System.out.print("   Thank you, good day!   ");
        scanner.close();
    }

    static void showBalance(double balance) {//method to display current bank balance
        System.out.println("-----------------");
        System.out.printf("$%.2f\n", balance);

    }

    static double deposit() {//method for deposits
        //System.out.printf("");
        double amount;
        System.out.print("Enter an amount to be deposited: ");
        amount = scanner.nextDouble();

        if (amount < 0) {
            System.out.println("-----------------");
            System.out.println("Amount can't be negative");
            return 0;
        } else {
            return amount;
        }

    }
    static double withdraw(double balance){//method to withdraw money
        double amount;
        System.out.println("Enter amount to be withdrawn: ");
        amount = scanner.nextDouble();

        if(amount > balance){
            System.out.println("-----------------");
            System.out.println("INSUFFICIENT FUNDS");
            return 0;
        } else if (amount<0) {
            System.out.println("-----------------");
            System.out.println("Amount cannot be negative");
            return 0;
        }else {
            return amount;
        }
    }
}