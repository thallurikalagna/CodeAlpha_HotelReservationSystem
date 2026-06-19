import java.util.Scanner;

public class CustomerPortal {

    private HotelManager hotelManager;
    private Scanner scanner;

    public CustomerPortal(HotelManager hotelManager) {

        this.hotelManager = hotelManager;
        this.scanner = new Scanner(System.in);
    }

    public void showMenu() {

        int choice;

        do {

            System.out.println("\n=================================================");
            System.out.println("            HOTEL RESERVATION SYSTEM");
            System.out.println("=================================================");
            System.out.println("1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. View Bookings");
            System.out.println("5. View Statistics");
            System.out.println("6. Exit");
            System.out.println("=================================================");

            System.out.print("Enter Choice : ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    hotelManager.displayAllRooms();
                    break;

                case 2:
                    bookRoom();
                    break;

                case 3:
                    cancelBooking();
                    break;

                case 4:
                    hotelManager.displayBookings();
                    break;

                case 5:
                    hotelManager.displayStatistics();
                    break;

                case 6:
                    System.out.println(
                        "\nThank You For Using Hotel Reservation System!"
                    );
                    break;

                default:
                    System.out.println(
                        "Invalid Choice!"
                    );
            }

        } while (choice != 6);
    }

    private void bookRoom() {

        System.out.println(
            "\n========== BOOK ROOM =========="
        );

        System.out.print(
            "Customer Name : "
        );
        String customerName =
                scanner.nextLine();

        System.out.print(
            "Room Number : "
        );
        int roomNumber =
                scanner.nextInt();

        System.out.print(
            "Number Of Days : "
        );
        int days =
                scanner.nextInt();

        scanner.nextLine();

        boolean booked =
                hotelManager.bookRoom(
                        customerName,
                        roomNumber,
                        days
                );

        if (booked) {

            System.out.println(
                "\nBooking Successful!"
            );

        } else {

            System.out.println(
                "\nRoom Not Available!"
            );
        }
    }

    private void cancelBooking() {

        System.out.println(
            "\n========== CANCEL BOOKING =========="
        );

        System.out.print(
            "Enter Room Number : "
        );

        int roomNumber =
                scanner.nextInt();

        scanner.nextLine();

        boolean cancelled =
                hotelManager.cancelBooking(
                        roomNumber
                );

        if (cancelled) {

            System.out.println(
                "\nBooking Cancelled Successfully!"
            );

        } else {

            System.out.println(
                "\nBooking Not Found!"
            );
        }
    }
}