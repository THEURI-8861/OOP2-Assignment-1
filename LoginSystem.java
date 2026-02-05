import java.util.Scanner;

public class LoginSystem {

    private static final String USERNAME = "Theuri";
    private static final String PASSWORD = "3185ruiru";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int attempts = 3;

        // Initialize car rental system
        RentalAgency agency = new RentalAgency();
        agency.addCar(new Car("Suzuki Swift", "KDB256W"));
        agency.addCar(new Car("Mercedes GLE", "KCV341Z"));
        agency.addCar(new Car("Jeep Wrangler", "Kdv877D"));

        // Login loop
        while (attempts > 0) {

            System.out.println("\nLogin Attempt Remaining: " + attempts);

            System.out.print("Enter Username: ");
            String inputUsername = sc.nextLine();

            System.out.print("Enter Password: ");
            String inputPassword = sc.nextLine(); // replace with masking if needed

            if (inputUsername.equals(USERNAME) && inputPassword.equals(PASSWORD)) {
                System.out.println("\nLogin Successful! Welcome " + inputUsername + ".");

                // After successful login, show available cars
                agency.showAvailableCars();

                // Let user rent a car
                System.out.print("\nEnter the number of the car you want to rent: ");
                try {
                    int choice = sc.nextInt();
                    sc.nextLine(); // consume newline

                    if (agency.rentCar(choice - 1)) {
                        System.out.println("Car rented successfully!");
                    } else {
                        System.out.println("Invalid choice or car already rented.");
                    }
                } catch (Exception e) {
                    System.out.println("Invalid input. Please enter a number.");
                    sc.nextLine(); // clear invalid input
                }

                sc.close();
                return; // exit program after renting
            } else {
                attempts--;
                System.out.println("Invalid username or password.");

                if (attempts == 0) {
                    System.out.println("\nMaximum attempts reached. Access denied.");
                } else {
                    System.out.println("Please try again.");
                }
            }
        }

        sc.close();
    }
}