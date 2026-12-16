
import model.TripPreferences;
import java.util.Scanner;

public class TripInput {

    public static TripPreferences getUserPreferences(Scanner sc) {

        System.out.println("\n==================================");
        System.out.println("       TRIPSPHERE TRIP PLANNER");
        System.out.println("==================================");

        // STARTING CITY
        String startingCity;

        while (true) {
            System.out.println("\nChoose starting city:");
            System.out.println("1. Chennai");
            System.out.println("2. Bengaluru");

            System.out.print("Enter choice: ");
            String choice = sc.nextLine().trim();

            if (choice.equals("1")) {
                startingCity = "Chennai";
                break;
            } else if (choice.equals("2")) {
                startingCity = "Bengaluru";
                break;
            } else {
                System.out.println("Invalid choice! Try again.");
            }
        }

        // BUDGET
        double budget;

        while (true) {
            System.out.print("\nEnter your total budget per person (Rs.): ");

            try {
                budget = Double.parseDouble(sc.nextLine().trim());

                if (budget > 0) {
                    break;
                }

                System.out.println("Budget must be greater than zero!");

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid amount!");
            }
        }

        // DURATION
        int duration;

        while (true) {
            System.out.print("\nEnter available trip duration (days): ");

            try {
                duration = Integer.parseInt(sc.nextLine().trim());

                if (duration >= 2) {
                    break;
                }

                System.out.println("Enter at least 2 days for a two-destination trip!");

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }
        }

        // INTERESTS
        String interests;

        while (true) {
            System.out.println("\nChoose your travel interest:");
            System.out.println("1. Nature and Mountains");
            System.out.println("2. Adventure");
            System.out.println("3. History and Heritage");
            System.out.println("4. Beaches");
            System.out.println("5. Temples and Culture");
            System.out.println("6. All Interests");

            System.out.print("Enter choice: ");
            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1":
                    interests = "nature,mountains";
                    break;
                case "2":
                    interests = "adventure";
                    break;
                case "3":
                    interests = "history,heritage";
                    break;
                case "4":
                    interests = "beach";
                    break;
                case "5":
                    interests = "temple,culture";
                    break;
                case "6":
                    interests = "all";
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
                    continue;
            }

            break;
        }

        // ACCOMMODATION
        String accommodation;

        while (true) {
            System.out.println("\nChoose accommodation preference:");
            System.out.println("1. Budget");
            System.out.println("2. Standard");
            System.out.println("3. Premium");

            System.out.print("Enter choice: ");
            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1":
                    accommodation = "BUDGET";
                    break;
                case "2":
                    accommodation = "STANDARD";
                    break;
                case "3":
                    accommodation = "PREMIUM";
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
                    continue;
            }

            break;
        }

        return new TripPreferences(
            startingCity,
            budget,
            duration,
            interests,
            accommodation
        );
    }
}
