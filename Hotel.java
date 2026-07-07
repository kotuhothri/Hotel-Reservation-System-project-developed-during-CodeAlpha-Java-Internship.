import java.util.ArrayList;
import java.util.List;

public class Hotel {

    private List<Room> rooms;
    private List<Booking> bookings;

    public Hotel() {

        rooms = new ArrayList<>();
        bookings = new ArrayList<>();

        // Standard Rooms
        rooms.add(new Room(101, "Standard", 1500));
        rooms.add(new Room(102, "Standard", 1500));

        // Deluxe Rooms
        rooms.add(new Room(201, "Deluxe", 2500));
        rooms.add(new Room(202, "Deluxe", 2500));

        // Suite Rooms
        rooms.add(new Room(301, "Suite", 5000));
    }

    // Display Available Rooms
    public void searchRooms() {

        System.out.println("\n========== AVAILABLE ROOMS ==========");

        boolean available = false;

        for (Room room : rooms) {

            if (room.isAvailable()) {

                System.out.println(room);
                System.out.println("------------------------------");
                available = true;
            }
        }

        if (!available) {
            System.out.println("No rooms available.");
        }
    }

    // Find Room by Number
    public Room findRoom(int roomNumber) {

        for (Room room : rooms) {

            if (room.getRoomNumber() == roomNumber) {
                return room;
            }

        }

        return null;
    }

    // Book Room
    public boolean bookRoom(String customerName,
                            String phone,
                            String checkIn,
                            String checkOut,
                            int roomNumber) {

        Room room = findRoom(roomNumber);

        if (room == null) {

            System.out.println("Room does not exist.");
            return false;

        }

        if (!room.isAvailable()) {

            System.out.println("Room already booked.");
            return false;

        }

        room.setAvailable(false);

        Booking booking = new Booking(
                customerName,
                phone,
                checkIn,
                checkOut,
                room
        );

        bookings.add(booking);

        FileManager.saveBookings(bookings);

        System.out.println("\nBooking Successful!");
        return true;
    }

    // Cancel Booking
    public void cancelBooking(String customerName) {

        Booking bookingToRemove = null;

        for (Booking booking : bookings) {

            if (booking.getCustomerName().equalsIgnoreCase(customerName)) {

                booking.getRoom().setAvailable(true);
                bookingToRemove = booking;
                break;

            }

        }

        if (bookingToRemove != null) {

            bookings.remove(bookingToRemove);
            FileManager.saveBookings(bookings);

            System.out.println("Booking Cancelled Successfully.");

        } else {

            System.out.println("Booking Not Found.");

        }

    }

    // View Bookings
    public void viewBookings() {

        if (bookings.isEmpty()) {

            System.out.println("\nNo Bookings Found.");
            return;

        }

        System.out.println("\n========== BOOKING DETAILS ==========");

        for (Booking booking : bookings) {

            System.out.println(booking);

        }

    }

    // Payment Simulation
    public void payment(double amount) {

        System.out.println("\nProcessing Payment...");

        try {

            Thread.sleep(1500);

        } catch (InterruptedException e) {

            e.printStackTrace();

        }

        System.out.println("Payment of " + amount + " RS Successful!");

    }

}