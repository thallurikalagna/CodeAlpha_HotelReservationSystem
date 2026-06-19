public class Main {

    public static void main(String[] args) {

        HotelManager hotelManager =
                new HotelManager();

        CustomerPortal customerPortal =
                new CustomerPortal(hotelManager);

        customerPortal.showMenu();
    }
}