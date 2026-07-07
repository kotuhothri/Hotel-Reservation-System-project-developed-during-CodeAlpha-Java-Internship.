public class Booking {

    private String customerName;
    private String phoneNumber;
    private String checkInDate;
    private String checkOutDate;
    private Room room;

    public Booking(String customerName,
                   String phoneNumber,
                   String checkInDate,
                   String checkOutDate,
                   Room room) {

        this.customerName = customerName;
        this.phoneNumber = phoneNumber;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.room = room;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getCheckInDate() {
        return checkInDate;
    }

    public String getCheckOutDate() {
        return checkOutDate;
    }

    public Room getRoom() {
        return room;
    }

    @Override
    public String toString() {

        return "Customer Name : " + customerName +
                "\nPhone Number : " + phoneNumber +
                "\nRoom Number : " + room.getRoomNumber() +
                "\nRoom Category : " + room.getCategory() +
                "\nPrice : ₹" + room.getPrice() +
                "\nCheck-In : " + checkInDate +
                "\nCheck-Out : " + checkOutDate +
                "\n------------------------------------";
    }
}