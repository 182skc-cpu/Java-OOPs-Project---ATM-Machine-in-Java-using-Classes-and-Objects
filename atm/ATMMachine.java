import java.util.Scanner;

class ATM {
    float balance;
    final int PIN;

    Scanner sc = new Scanner(System.in);
	

    ATM(float balance, int PIN) {
	this.balance=balance;
	this.PIN=PIN;

        System.out.print("Enter your PIN: ");
	
        int enteredPin = sc.nextInt();

        if (enteredPin == PIN) {
            menu();
        } else {
            System.out.println("Invalid PIN!");
        }
    }

    public void menu() {
        System.out.println("\n===== ATM MENU ====="); 
        System.out.println("1. Check A/C Balance");
        System.out.println("2. Withdraw Money");
        System.out.println("3. Deposit Money");
        System.out.println("4. Exit");

        System.out.print("Enter your choice: ");
        int opt = sc.nextInt();

        switch (opt) {
            case 1:
                checkBalance();
                break;

            case 2:
                withdrawMoney();
                break;

            case 3:
                depositMoney();
                break;

            case 4:
                System.out.println("Thank you for using the ATM.");
                return;

            default:
                System.out.println("Enter a valid choice.");
                menu();
        }
    }

    public void checkBalance() {
        System.out.println("Balance: " + balance);
        menu();
    }

    public void withdrawMoney() {
        System.out.print("Enter amount to withdraw: ");
        float amount = sc.nextFloat();

        if (amount > balance) {
            System.out.println("Insufficient Balance.");
        } else {
            balance = amount;
            System.out.println("Amount withdrawn successfully.");
        }

        menu();
    }

    public void depositMoney() {
        System.out.print("Enter the deposit amount: ");
        float amount = sc.nextFloat();

        balance += amount;
        System.out.println("Amount deposited successfully.");

        menu();
    }
}

public class ATMMachine {
    public static void main(String[] args) {
        ATM obj = new ATM(0, 1010);       
    }
}


