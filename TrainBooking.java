class TrainBooking extends TravelBooking {
    private int   seatNumber;
    private double baseFare;

    public TrainBooking (String passengerName,int bookingId, int seatNumber, double baseFare) {
        super(passengerName, bookingId);
         this.seatNumber = seatNumber;
        this.baseFare = baseFare;
    }

    @Override
    double   calculateFare() {
         return baseFare;
      }

      @Override
    void reserveSeat() {
         System.out.println("Train seat reserved: " + seatNumber);
    }

    @Override
     public String toString() {
          return "TrainBooking | " + passengerName + "  | Fare: " + calculateFare();
    }
}