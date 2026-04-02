class FlightBooking extends TravelBooking {
    private double  ticketPrice;
    private int luggageWeight;

    public FlightBooking(String passengerName, int bookingId, double ticketPrice, int luggageWeight) {
        super(passengerName, bookingId);
        this.ticketPrice = ticketPrice;
        this.luggageWeight = luggageWeight;
    }

    // Getter & Setter (Encapsulation)
    public int getLuggageWeight() {
        return luggageWeight;
    }

    public void setLuggageWeight(int luggageWeight) {
        this .luggageWeight = luggageWeight;
    }

    @Override
     double calculateFare() {
        return  ticketPrice + (luggageWeight * 10);
       }

    @Override
    void  reserveSeat() {
        System.out.println("Flight seat reserved.");
           }

      @Override
    public String toString() {
        return  "FlightBooking | " + passengerName + " | Fare: " + calculateFare();
    }
}