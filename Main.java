import java.util.ArrayList;
import java.util.Scanner;
public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static String readText(String message) {
        System.out.print(message);
        return scanner.nextLine().trim();
    }
    private static int readNumber(String message) {
        while (true) {
            try {
                return Integer.parseInt(readText(message));
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a whole number.");
            }
        }
    }
    private static double readPrice(String message) {
        while (true) {
            try {
                return Double.parseDouble(readText(message));
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a valid price.");
            }
        }
    }
    private static void showMenu() {
        System.out.println("\n=== MOVIE TICKET RESERVATION ===");
        System.out.println("1. View movies");
        System.out.println("2. Add movie");
        System.out.println("3. Update movie");
        System.out.println("4. Delete movie");
        System.out.println("5. View showtimes");
        System.out.println("6. Add showtime");
        System.out.println("7. Reserve seats");
        System.out.println("8. View reservations");
        System.out.println("9. Cancel reservation");
        System.out.println("0. Exit");
    }
    public static void main(String[] args) {
        MovieService service = new MovieService();
        int choice;
        do {
            showMenu();
            choice = readNumber("Choose an option: ");
            if (choice == 1) {
                service.listMovies();
            } else if (choice == 2) {
                String title = readText("Movie title: ");
                String genre = readText("Genre: ");
                int duration = readNumber("Duration in minutes: ");
                service.addMovie(title, genre, duration);
            } else if (choice == 3) {
                int id = readNumber("Movie ID to update: ");
                String title = readText("New title: ");
                String genre = readText("New genre: ");
                int duration = readNumber("New duration in minutes: ");
                service.updateMovie(id, title, genre, duration);
            } else if (choice == 4) {
                service.deleteMovie(readNumber("Movie ID to delete: "));
            } else if (choice == 5) {
                service.listShowtimes();
            } else if (choice == 6) {
                int movieId = readNumber("Movie ID: ");
                String date = readText("Date (YYYY-MM-DD): ");
                String time = readText("Time (HH:MM): ");
                double price = readPrice("Ticket price: ");
                service.addShowtime(movieId, date, time, price);
            } else if (choice == 7) {
                service.listShowtimes();
                int showtimeId = readNumber("Showtime ID: ");
                String customer = readText("Customer name: ");
                String seatText = readText("Seats, separated by commas (example A1,A2): ");
                String[] seatParts = seatText.toUpperCase().split(",");
                ArrayList<String> seats = new ArrayList<>();
                for (String seat : seatParts) seats.add(seat.trim());
                service.reserveSeats(showtimeId, customer, seats);
            } else if (choice == 8) {
                service.listReservations();
            } else if (choice == 9) {
                service.cancelReservation(readNumber("Reservation ID to cancel: "));
            } else if (choice == 0) {
                System.out.println("Goodbye!");
            } else {
                System.out.println("Please choose an option from the menu.");
            }
        } while (choice != 0);
        scanner.close();
    }
}
