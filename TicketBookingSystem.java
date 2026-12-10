import java.util.Scanner;

public class TicketBookingSystem {

    private static final Scanner scanner = new Scanner(System.in);
    private static final Seat[] seats = loadSeats();

    public static void main(String[] args) {

        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt("Choose an option: ");

            switch (choice) {
                case 1:
                    viewSeats();
                    break;
                case 2:
                    bookSeats();
                    break;
                case 3:
                    cancelBooking();
                    break;
                case 4:
                    running = false;
                    System.out.println("Thank you! Goodbye.");
                    break;
                default:
                    System.out.println("Invalid option. Please choose 1-4.");
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("================================");
        System.out.println("      TICKET BOOKING SYSTEM");
        System.out.println("================================");
        System.out.println("1. View Seats");
        System.out.println("2. Book Seats");
        System.out.println("3. Cancel Booking");
        System.out.println("4. Exit");
    }

    private static Seat[] loadSeats() {
        return new Seat[] {
            new RegularSeat(1),
            new RegularSeat(2),
            new RegularSeat(3),
            new RegularSeat(4),
            new RegularSeat(5),
            new RegularSeat(6),
            new RegularSeat(7),
            new RegularSeat(8),
            new VipSeat(9),
            new VipSeat(10),
            new VipSeat(11),
            new VipSeat(12)
        };
    }

    private static void viewSeats() {
        System.out.println();
        System.out.printf("%-6s %-9s %-10s %s%n", "Seat", "Type", "Price", "Status");
        System.out.println("-------------------------------------");
        for (Seat seat : seats) {
            System.out.printf("%-6d %-9s PHP %-6.2f %s%n",
                    seat.getSeatNumber(), seat.getSeatType(),
                    seat.getPrice(), seat.getStatus());
        }
    }

    private static Seat findSeat(int number) {
        for (Seat seat : seats) {
            if (seat.getSeatNumber() == number) {
                return seat;
            }
        }
        return null;
    }

    private static int countOpenSeats() {
        int open = 0;
        for (Seat seat : seats) {
            if (!seat.isBooked()) {
                open++;
            }
        }
        return open;
    }

    private static void bookSeats() {
        int available = countOpenSeats();
        if (available == 0) {
            System.out.println("Sorry, all seats are booked.");
            return;
        }

        viewSeats();

        int count = readInt("How many seats do you want to book? ");
        if (count < 1 || count > available) {
            System.out.println("Please enter a number between 1 and " + available + ".");
            return;
        }

        Seat[] chosenSeats = new Seat[count];
        int chosenCount = 0;

        while (chosenCount < count) {
            int number = readInt("Enter seat number (" + (chosenCount + 1) + " of " + count + "): ");
            Seat seat = findSeat(number);

            if (seat == null) {
                System.out.println("Seat " + number + " does not exist.");
            } else if (seat.isBooked()) {
                System.out.println("Seat " + number + " is already booked.");
            } else if (isChosen(chosenSeats, chosenCount, seat)) {
                System.out.println("You already picked seat " + number + ".");
            } else {
                chosenSeats[chosenCount++] = seat;
            }
        }

        double total = 0.0;
        System.out.println();
        for (int i = 0; i < chosenCount; i++) {
            Seat seat = chosenSeats[i];
            seat.book();
            System.out.println("Seat " + seat.getSeatNumber() + " (" + seat.getSeatType()
                    + ") - PHP " + String.format("%.2f", seat.getPrice()));
            total += seat.getPrice();
        }

        System.out.printf("Total payment: PHP %.2f%n", total);
        System.out.println("Booking confirmed!");
    }

    private static boolean isChosen(Seat[] chosen, int chosenCount, Seat seat) {
        for (int i = 0; i < chosenCount; i++) {
            if (chosen[i] == seat) {
                return true;
            }
        }
        return false;
    }

    private static void cancelBooking() {
        int number = readInt("Enter seat number to cancel: ");
        Seat seat = findSeat(number);

        if (seat == null) {
            System.out.println("Seat " + number + " does not exist.");
        } else if (seat.cancel()) {
            System.out.printf("Seat %d cancelled. Refund: PHP %.2f%n",
                    number, seat.getPrice());
        } else {
            System.out.println("Seat " + number + " is not booked.");
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);

            if (!scanner.hasNextLine()) {
                System.out.println();
                System.exit(0);
            }

            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }
}