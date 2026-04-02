abstract class TravelBooking {
    protected String passengerName;
       protected int bookingId;

    // Constructor
    public TravelBooking(String passengerName, int bookingId) {
        this.passengerName = passengerName;
           this.bookingId = bookingId;
    }

    // Abstract methods
    abstract double calculateFare();
      abstract void reserveSeat ();

    // Concrete method
    public void displayBasicInfo() {
        System.out.println("Passenger: " +   passengerName + ", Booking ID: " + bookingId);
    }

    // Final method (cannot be overridden)
    public final void bookingConfirmed() {
        System.out.println("Booking confirmed successfully!");
    }
}