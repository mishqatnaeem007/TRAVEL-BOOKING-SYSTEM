class BusBooking extends TravelBooking {
    private int distance;
    private double ratePerKm;

    public BusBooking(String passengerName, int bookingId, int distance, double ratePerKm) {
        super(passengerName, bookingId);
        this.distance = distance;
        this.ratePerKm = ratePerKm;
    }

    @Override
    double calculateFare() {
        return distance * ratePerKm;
    }

    @Override
    void reserveSeat() {
        System.out.println("Bus seat reserved.");
    }

    @Override
    public String toString() {
        return "BusBooking | " + passengerName + " | Fare: " + calculateFare();
    }
}