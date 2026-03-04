class DoloExecutor {

    public static void main(String[] args) {

        Dolo dolo = new Dolo();

        dolo.mg = 650;
        int mg = dolo.mg;

        dolo.expiryDate = "12-12-2027";
        String expiryDate = dolo.expiryDate;

        dolo.isAvailable = true;
        boolean isAvailable = dolo.isAvailable;

        dolo.price = 30.50;
        double price = dolo.price;

        dolo.manufacturer = "MicroLabs";
        String manufacturer = dolo.manufacturer;

        dolo.quantity = 10;
        int quantity = dolo.quantity;

        dolo.isTablet = true;
        boolean isTablet = dolo.isTablet;

        dolo.batchNumber = "DL1234";
        String batchNumber = dolo.batchNumber;

        System.out.println("MG is : " + mg);
System.out.println("Expiry date is : " + expiryDate);
System.out.println("Is available : " + isAvailable);
System.out.println("Price is : " + price);
System.out.println("Manufacturer is : " + manufacturer);
System.out.println("Quantity is : " + quantity);
System.out.println("Is tablet : " + isTablet);
System.out.println("Batch number is : " + batchNumber);
System.out.println("Dolo details printed");
    }
}