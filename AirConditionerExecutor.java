class AirConditionerExecutor {

    public static void main(String[] ac) {

        double price = AirConditioner.getPrice();
        String brand = AirConditioner.getBrand();
        String manufacturer = AirConditioner.getManufacturer();
        String model = AirConditioner.getModel();
        String capacity = AirConditioner.getCapacity();
        String rating = AirConditioner.getEnergyRating();
        String compressor = AirConditioner.getCompressorType();
        String cooling = AirConditioner.getCoolingCapacity();
        String refrigerant = AirConditioner.getRefrigerant();
        String colour = AirConditioner.getColour();

        System.out.println("Air Conditioner Details......");
        System.out.println("Brand: " + brand);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Model: " + model);
        System.out.println("Capacity: " + capacity);
        System.out.println("Energy Rating: " + rating);
        System.out.println("Compressor Type: " + compressor);
        System.out.println("Cooling Capacity: " + cooling);
        System.out.println("Refrigerant: " + refrigerant);
        System.out.println("Colour: " + colour);
        System.out.println("Price: ₹" + price);
    }
}