import java.util.Scanner;

public class UnitConverter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("1. Kilometers to Miles");
        System.out.println("2. Kilograms to Pounds");
        System.out.println("3. Celsius to Fahrenheit");
        System.out.print("Choose (1-3): ");

        if (!input.hasNextInt()) {
            System.out.println("Please type 1, 2 or 3.");
            return;
        }
        int choice = input.nextInt();
        if (choice < 1 || choice > 3) {
            System.out.println("Please type 1, 2 or 3.");
            return;
        }

        System.out.print("Enter value: ");
        if (!input.hasNextDouble()) {
            System.out.println("Please type a number.");
            return;
        }
        double value = input.nextDouble();

        if (choice == 1) {
            System.out.printf("%.2f km = %.2f miles%n", value, value * 0.621371);
        } else if (choice == 2) {
            System.out.printf("%.2f kg = %.2f pounds%n", value, value * 2.20462);
        } else {
            System.out.printf("%.2f C = %.2f F%n", value, value * 9 / 5 + 32);
        }
    }
}
