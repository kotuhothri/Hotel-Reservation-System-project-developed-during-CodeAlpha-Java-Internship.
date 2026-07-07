import java.util.Scanner;

public class HotelReservationSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Hotel hotel = new Hotel();

        int choice;

        do {

            System.out.println("\n=================================");
            System.out.println("     HOTEL RESERVATION SYSTEM");
            System.out.println("=================================");
            System.out.println("1. Search Available Rooms");
            System.out.println("2. Book a Room");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. View Booking Details");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // Clear buffer

            switch (choice) {

                case 1:

                    hotel.searchRooms();
                    break;

                case 2:

                    System.out.print("Enter Customer Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Phone Number: ");
                    String phone = sc.nextLine();

                    System.out.print("Enter Check-In Date (dd-mm-yyyy): ");
                    String checkIn = sc.nextLine();

                    System.out.print("Enter Check-Out Date (dd-mm-yyyy): ");
                    String checkOut = sc.nextLine();

                    hotel.searchRooms();

                    System.out.print("Enter Room Number to Book: ");
                    int roomNo = sc.nextInt();

                    Room room = hotel.findRoom(roomNo);

                    if (room == null) {

                        System.out.println("Invalid Room Number.");
                        break;

                    }

                    if (!room.isAvailable()) {

                        System.out.println("Sorry! Room is already booked.");
                        break;

                    }

                    System.out.println("\nRoom Charges: ₹" + room.getPrice());

                    System.out.print("Enter Payment Amount: ₹");
                    double amount = sc.nextDouble();

                    if (amount < room.getPrice()) {

                        System.out.println("Insufficient Payment.");
                        break;

                    }

                    hotel.payment(amount);

                    hotel.bookRoom(
                            name,
                            phone,
                            checkIn,
                            checkOut,
                            roomNo);

                    break;

                case 3:

                    sc.nextLine();

                    System.out.print("Enter Customer Name to Cancel Booking: ");
                    String cancelName = sc.nextLine();

                    hotel.cancelBooking(cancelName);

                    break;

                case 4:

                    hotel.viewBookings();
                    break;

                case 5:

                    System.out.println("\nThank you for using Hotel Reservation System.");
                    break;

                default:

                    System.out.println("Invalid Choice!");

            }

        } while (choice != 5);

        sc.close();

    }

}