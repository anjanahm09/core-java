class BarExecutor {

    public static void main(String[] args) {

        Bar bar = new Bar();

        bar.name = "SkyBar";
        String name = bar.name;

        bar.capacity = 200;
        int capacity = bar.capacity;

        bar.hasDanceFloor = true;
        boolean hasDanceFloor = bar.hasDanceFloor;

        bar.licenseNumber = "LIC123";
        String licenseNumber = bar.licenseNumber;

        bar.entryFee = 500.50;
        double entryFee = bar.entryFee;

        bar.servesAlcohol = true;
        boolean servesAlcohol = bar.servesAlcohol;

        bar.openingTime = "6PM";
        String openingTime = bar.openingTime;

        bar.closingTime = "12AM";
        String closingTime = bar.closingTime;

        System.out.println("The bar name is : " + name);
System.out.println("The capacity is : " + capacity);
System.out.println("Has dance floor : " + hasDanceFloor);
System.out.println("License number is : " + licenseNumber);
System.out.println("Entry fee is : " + entryFee);
System.out.println("Serves alcohol : " + servesAlcohol);
System.out.println("Opening time is : " + openingTime);
System.out.println("Closing time is : " + closingTime);
System.out.println("Bar details printed");
    }
}