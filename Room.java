public class Room {

    private int roomNumber;
    private String roomType;
    private double pricePerDay;
    private boolean available;

    public Room(int roomNumber,
                String roomType,
                double pricePerDay) {

        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.pricePerDay = pricePerDay;
        this.available = true;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public String getRoomType() {
        return roomType;
    }

    public double getPricePerDay() {
        return pricePerDay;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void displayRoom() {

        String status;

        if (available) {
            status = "Available";
        } else {
            status = "Booked";
        }

        System.out.printf(
            "%-10d %-15s %-12.2f %-12s%n",
            roomNumber,
            roomType,
            pricePerDay,
            status
        );
    }
}