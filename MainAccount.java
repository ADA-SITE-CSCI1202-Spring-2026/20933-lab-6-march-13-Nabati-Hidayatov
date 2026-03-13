import java.util.Scanner;

public class MainAccount {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter account number: ");
        int number = input.nextInt();
        input.nextLine();

        System.out.print("Enter account holder name: ");
        String name = input.nextLine();

        System.out.print("Enter starting balance: ");
        double balance = input.nextDouble();

        Account acc = new Account(number, name, balance);

        System.out.print("Enter deposit amount: ");
        double deposit = input.nextDouble();
        acc.deposit(deposit);

        System.out.println("Balance after deposit: " + acc.getBalance());

        try {

            System.out.print("Enter withdraw amount: ");
            double withdraw = input.nextDouble();

            acc.withdraw(withdraw);

        } catch (InvalidAmountException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("Final balance: " + acc.getBalance());

        input.close();
    }
}