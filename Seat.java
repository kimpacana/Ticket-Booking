<<<<<<< HEAD
public abstract class Seat implements Bookable {

    private final int seatNumber;
    private boolean booked;

    public Seat(int seatNumber) {
        this.seatNumber = seatNumber;
        this.booked = false;
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    public boolean isBooked() {
        return booked;
    }

    public String getStatus() {
        return booked ? "Booked" : "Open";
    }

    public abstract String getSeatType();

    public abstract double getPrice();

    @Override
    public boolean book() {
        if (booked) {
            return false;
        }
        booked = true;
        return true;
    }

    @Override
    public boolean cancel() {
        if (!booked) {
            return false;
        }
        booked = false;
        return true;
    }
}
=======
private static Seat[] loadSeats() {

    return new Seat[] {
        new RegularSeat(1),
        new RegularSeat(2),
        new RegularSeat(3),
        new RegularSeat(4),
        new RegularSeat(5),
        new RegularSeat(6),
        new RegularSeat(7),
        new RegularSeat(😎,
        new VipSeat(9),
        new VipSeat(10),
        new VipSeat(11),
        new VipSeat(12)
    };
}
>>>>>>> 26997c6 (Update Bookable and Seat classes)
