import java.util.Scanner;

interface Bookable {
    boolean book();
    boolean cancel();
}

public class TicketBookingSystem {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("      TICKET BOOKING SYSTEM");
        System.out.println("================================");

        System.out.println("1. View Seats");
        System.out.println("2. Book Seats");
        System.out.println("3. Cancel Booking");
        System.out.println("4. Exit");

        scanner.close();
    }
}
