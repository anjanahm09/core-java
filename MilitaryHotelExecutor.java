class MilitaryHotelExecutor {

    public static void main(String[] hotels) {

        MilitaryHotel hotel = new MilitaryHotel();

        hotel.location = "Bangalore";
        String location = hotel.location;

        hotel.rating = 5;
        int rating = hotel.rating;

        hotel.isOpen = true;
        boolean isOpen = hotel.isOpen;

        hotel.ownerName = "Mahantesh";
        String ownerName = hotel.ownerName;

        hotel.numberOfTables = 25;
        int numberOfTables = hotel.numberOfTables;

        hotel.averageCost = 250.75;
        double averageCost = hotel.averageCost;

        hotel.servesNonVeg = true;
        boolean servesNonVeg = hotel.servesNonVeg;

        hotel.contactNumber = 9876543210L;
        long contactNumber = hotel.contactNumber;

        System.out.println("The hotel location is : " + location);
System.out.println("The hotel rating is : " + rating);
System.out.println("Is the hotel open : " + isOpen);
System.out.println("The owner name is : " + ownerName);
System.out.println("Number of tables : " + numberOfTables);
System.out.println("Average cost is : " + averageCost);
System.out.println("Serves non-veg : " + servesNonVeg);
System.out.println("Contact number is : " + contactNumber);
System.out.println("Military hotel details printed");
    }
}