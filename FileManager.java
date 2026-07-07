import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class FileManager {

    public static void saveBookings(List<Booking> bookings) {

        try {

            FileWriter writer = new FileWriter("bookings.txt");

            for (Booking booking : bookings) {

                writer.write(booking.toString());
                writer.write("\n");

            }

            writer.close();

        } catch (IOException e) {

            System.out.println("Error saving bookings.");

        }

    }

}