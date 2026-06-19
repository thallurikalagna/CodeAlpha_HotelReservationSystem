public class Booking {

    private String customerName;
    private Room room;
    private int numberOfDays;
    private double totalAmount;

    public Booking(String customerName,
                   Room room,
                   int numberOfDays) {

        this.customerName = customerName;
        this.room = room;
        this.numberOfDays = numberOfDays;

        this.totalAmount =
                room.getPricePerDay() * numberOfDays;
    }

    public String getCustomerName() {
        return customerName;
    }

    public Room getRoom() {
        return room;
    }

    public int getNumberOfDays() {
        return numberOfDays;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void displayBooking() {

        System.out.println(
            "Customer Name : " + customerName);

        System.out.println(
            "Room Number   : "
            + room.getRoomNumber());

        System.out.println(
            "Room Type     : "
            + room.getRoomType());

        System.out.println(
            "Days          : "
            + numberOfDays);

        System.out.println(
            "Total Amount  : ₹"
            + totalAmount);
    }
}