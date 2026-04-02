public class Test {
    public static void main(String[] args) {
        // Upcasting
          TravelBooking b1 = new FlightBooking("Hannan", 101, 5000, 5);
        TravelBooking  b2 = new TrainBooking("Ahmed", 102, 12, 1500);
        TravelBooking b3  = new BusBooking("Bilal", 103, 200, 5);

        TravelBooking[] bookings = {b1, b2, b3};

        // BEFORE MODIFICATION
        System.out.println("Before Modification:");
        for (TravelBooking b: bookings) {
                System.out.println(b);
        }

        // Loop 1 (instanceof update)
        for (TravelBooking b : bookings) {
            if (b instanceof FlightBooking) {
                  ((FlightBooking) b).setLuggageWeight(10);
            }
        }

        // Loop 2 (instanceof + condition)
        for (TravelBooking b : bookings) {
            if (b instanceof BusBooking && b.calculateFare() < 1500) {
                System.out.println("Cheap bus booking detected.");
            }
        }
        // AFTER MODIFICATION
        System.out.println("\nAfter Modification:");
        for (TravelBooking b : bookings) {
            System.out.println(b);
            b.reserveSeat();
            b.bookingConfirmed();}}
}