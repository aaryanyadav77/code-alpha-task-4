
import java.util.*;

public class HotelReservationSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Room[] rooms = {
                new Room(101, "Standard", 1500),
                new Room(102, "Standard", 1500),
                new Room(201, "Deluxe", 2500),
                new Room(202, "Deluxe", 2500),
                new Room(301, "Suite", 4000)
        };

        ArrayList<Reservation> bookings = new ArrayList<>();

        int bookingId = 1001;

        while (true) {

            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. Search Available Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. View Bookings");
            System.out.println("4. Cancel Booking");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            if (choice == 1) {

                for (Room room : rooms) {
                    room.displayRoom();
                }

            }

            else if (choice == 2) {

                System.out.print("Enter room number: ");
                int number = sc.nextInt();

                Room selected = null;

                for (Room room : rooms) {
                    if (room.getRoomNumber() == number) {
                        selected = room;
                        break;
                    }
                }

                if (selected == null ||
                        !selected.isAvailable()) {

                    System.out.println("Room unavailable!");

                    continue;
                }

                sc.nextLine();

                System.out.print("Customer name: ");
                String name = sc.nextLine();

                System.out.print("Email: ");
                String email = sc.nextLine();

                System.out.print("Phone: ");
                String phone = sc.nextLine();

                System.out.print("Number of days: ");
                int days = sc.nextInt();

                if (days <= 0) {
                    System.out.println("Invalid days!");
                    continue;
                }

                Customer customer = new Customer(name, email, phone);

                Reservation reservation = new Reservation(bookingId++, customer,
                        selected, days);

                System.out.println("Total payment: Rs. " +
                        selected.getPrice() * days);

                System.out.print(
                        "Confirm simulated payment? (yes/no): ");

                String payment = sc.next();

                if (payment.equalsIgnoreCase("yes")) {

                    selected.setAvailable(false);
                    bookings.add(reservation);

                    System.out.println("Payment successful!");
                    reservation.displayBooking();

                } else {
                    System.out.println("Booking cancelled.");
                }

            }

            else if (choice == 3) {

                if (bookings.isEmpty()) {
                    System.out.println("No bookings found.");
                }

                for (Reservation r : bookings) {
                    r.displayBooking();
                }

            }

            else if (choice == 4) {

                System.out.print("Enter booking ID: ");
                int id = sc.nextInt();

                Reservation found = null;

                for (Reservation r : bookings) {
                    if (r.getBookingId() == id) {
                        found = r;
                        break;
                    }
                }

                if (found != null) {

                    found.getRoom().setAvailable(true);
                    bookings.remove(found);

                    System.out.println("Booking cancelled!");

                } else {
                    System.out.println("Booking not found!");
                }

            }

            else if (choice == 5) {

                System.out.println("Thank you!");
                break;

            }

            else {
                System.out.println("Invalid choice!");
            }
        }

        sc.close();
    }
}
