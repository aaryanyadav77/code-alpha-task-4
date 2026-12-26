
public class Reservation {

    private int bookingId;
    private Customer customer;
    private Room room;
    private int days;
    private double totalAmount;

    public Reservation(int bookingId,
            Customer customer,
            Room room, int days) {

        this.bookingId = bookingId;
        this.customer = customer;
        this.room = room;
        this.days = days;
        this.totalAmount = room.getPrice() * days;
    }

    public int getBookingId() {
        return bookingId;
    }

    public Room getRoom() {
        return room;
    }

    public void displayBooking() {

        System.out.println("\n===== BOOKING DETAILS =====");
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Customer: " + customer.getName());
        System.out.println("Email: " + customer.getEmail());
        System.out.println("Phone: " + customer.getPhone());
        System.out.println("Room: " + room.getRoomNumber());
        System.out.println("Category: " + room.getCategory());
        System.out.println("Days: " + days);
        System.out.println("Total: Rs. " + totalAmount);
        System.out.println("Payment: Successful");
    }
}
