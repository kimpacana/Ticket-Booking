<<<<<<< HEAD
public interface Bookable {
    boolean book();
    boolean cancel();
}
=======
abstract class Seat implements Bookable {

    private int seatNumber;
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
public interface Bookable {
    boolean book();
    boolean cancel();
}
>>>>>>> 26997c6 (Update Bookable and Seat classes)
