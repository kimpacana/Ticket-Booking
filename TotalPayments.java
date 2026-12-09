double total = 0.0;

for (int i = 0; i < chosenCount; i++) {

    Seat seat = chosenSeats[i];

    System.out.println(
        seat.getSeatType() + " - PHP " + seat.getPrice()
    );

    total += seat.getPrice();
}

System.out.printf("Total payment: PHP %.2f%n", total);
Kim
private static int readInt(String prompt) {

    while (true) {

        System.out.print(prompt);

        String input = scanner.nextLine().trim();

        try {
            return Integer.parseInt(input);

        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number.");
        }
    }
}
