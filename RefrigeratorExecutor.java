class RefrigeratorExecutor {

    public static void main(String[] fridge) {

        double price = Refrigerator.getPrice();
        String brand = Refrigerator.getBrand();
        String manufacturer = Refrigerator.getManufacturer();
        String model = Refrigerator.getModel();
        String capacity = Refrigerator.getCapacity();
        String energyRating = Refrigerator.getEnergyRating();
        String coolingType = Refrigerator.getCoolingType();
        String compressor = Refrigerator.getCompressorType();
        String doors = Refrigerator.getNumberOfDoors();
        String colour = Refrigerator.getColour();

        System.out.println("Refrigerator Details ......");
        System.out.println("Brand: " + brand);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Model: " + model);
        System.out.println("Capacity: " + capacity);
        System.out.println("Energy Rating: " + energyRating);
        System.out.println("Cooling Type: " + coolingType);
        System.out.println("Compressor Type: " + compressor);
        System.out.println("Number of Doors: " + doors);
        System.out.println("Colour: " + colour);
        System.out.println("Price: ₹" + price);
    }
}