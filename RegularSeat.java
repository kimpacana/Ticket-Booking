class RegularSeat extends Seat {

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

class VipSeat extends Seat {

    public VipSeat(int seatNumber) {
        super(seatNumber);
    }

    @Override
    public String getSeatType() {
        return "VIP";
    }

    @Override
    public double getPrice() {
        return 500.00;
    }
}