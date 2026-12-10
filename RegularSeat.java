public class RegularSeat extends Seat {

    public RegularSeat(int seatNumber) {
        super(seatNumber);
    }

    @Override
    public String getSeatType() {
        return "Regular";
    }

    @Override
    public double getPrice() {
        return 250.00;
    }
}