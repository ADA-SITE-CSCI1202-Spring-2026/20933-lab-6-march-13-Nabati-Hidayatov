import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        try {

            System.out.print("Enter part number: ");
            String partNumber = input.nextLine();

            System.out.print("Enter part description: ");
            String description = input.nextLine();

            System.out.print("Enter quantity: ");
            int quantity = input.nextInt();

            System.out.print("Enter price: ");
            double price = input.nextDouble();
            input.nextLine();

            Invoice invoice = new Invoice(partNumber, description, quantity, price);

            System.out.println(invoice);

        } catch (IllegalArgumentException e) {
            System.out.println("Invoice Error: " + e.getMessage());
        }

        try {

            System.out.print("\nEnter animal name: ");
            String animalName = input.nextLine();

            System.out.print("Enter owner name: ");
            String ownerName = input.nextLine();

            System.out.print("Enter age: ");
            int age = input.nextInt();
            input.nextLine();

            System.out.print("Enter dog breed: ");
            String breed = input.nextLine();

            Dog dog = new Dog(animalName, ownerName, age, breed);

            System.out.println("\nDog Info:");
            System.out.println(dog);

        } catch (IllegalArgumentException e) {
            System.out.println("Animal Error: " + e.getMessage());
        }

        input.close();
    }
}