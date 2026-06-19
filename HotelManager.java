import java.util.ArrayList;

public class HotelManager {

    private ArrayList<Room> rooms;
    private ArrayList<Booking> bookings;

    public HotelManager() {

        rooms = new ArrayList<>();
        bookings = new ArrayList<>();

        addDefaultRooms();
    }

    private void addDefaultRooms() {

        rooms.add(new Room(101, "Standard", 1000));
        rooms.add(new Room(102, "Standard", 1000));

        rooms.add(new Room(201, "Deluxe", 2000));
        rooms.add(new Room(202, "Deluxe", 2000));

        rooms.add(new Room(301, "Suite", 3500));
        rooms.add(new Room(302, "Suite", 3500));
    }

    public void displayAllRooms() {

        System.out.println("\n==============================================================");
        System.out.printf("%-10s %-15s %-12s %-12s%n",
                "ROOM NO",
                "TYPE",
                "PRICE",
                "STATUS");
        System.out.println("==============================================================");

        for (Room room : rooms) {
            room.displayRoom();
        }

        System.out.println("==============================================================");
    }

    public Room searchRoom(int roomNumber) {

        for (Room room : rooms) {

            if (room.getRoomNumber() == roomNumber) {
                return room;
            }
        }

        return null;
    }

    public boolean bookRoom(String customerName,
                            int roomNumber,
                            int days) {

        Room room = searchRoom(roomNumber);

        if (room == null) {
            return false;
        }

        if (!room.isAvailable()) {
            return false;
        }

        room.setAvailable(false);

        Booking booking =
                new Booking(customerName,
                            room,
                            days);

        bookings.add(booking);

        return true;
    }

    public boolean cancelBooking(int roomNumber) {

        for (Booking booking : bookings) {

            if (booking.getRoom()
                    .getRoomNumber() == roomNumber) {

                booking.getRoom()
                       .setAvailable(true);

                bookings.remove(booking);

                return true;
            }
        }

        return false;
    }

    public void displayBookings() {

        if (bookings.isEmpty()) {

            System.out.println(
                "\nNo Bookings Available."
            );

            return;
        }

        System.out.println(
            "\n================ BOOKINGS ================"
        );

        for (Booking booking : bookings) {

            booking.displayBooking();

            System.out.println(
                "------------------------------------------"
            );
        }
    }

    public int getTotalRooms() {
        return rooms.size();
    }

    public int getBookedRooms() {

        int count = 0;

        for (Room room : rooms) {

            if (!room.isAvailable()) {
                count++;
            }
        }

        return count;
    }

    public int getAvailableRooms() {

        int count = 0;

        for (Room room : rooms) {

            if (room.isAvailable()) {
                count++;
            }
        }

        return count;
    }

    public double getOccupancyRate() {

        return (getBookedRooms() * 100.0)
                / getTotalRooms();
    }

    public void displayStatistics() {

        System.out.println(
            "\n================================================="
        );

        System.out.println(
            "                HOTEL STATISTICS"
        );

        System.out.println(
            "================================================="
        );

        System.out.println(
            "Total Rooms      : "
            + getTotalRooms()
        );

        System.out.println(
            "Available Rooms  : "
            + getAvailableRooms()
        );

        System.out.println(
            "Booked Rooms     : "
            + getBookedRooms()
        );

        System.out.printf(
            "Occupancy Rate   : %.2f%%\n",
            getOccupancyRate()
        );

        System.out.println(
            "================================================="
        );
    }
}