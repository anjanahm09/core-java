class WashingMachineExecutor {

    public static void main(String[] machine) {

        double price = WashingMachine.getPrice();
        String brand = WashingMachine.getBrand();
        String manufacturer = WashingMachine.getManufacturer();
        String model = WashingMachine.getModel();
        String capacity = WashingMachine.getCapacity();
        String loading = WashingMachine.getLoadingType();
        String rating = WashingMachine.getEnergyRating();
        String spin = WashingMachine.getSpinSpeed();
        String programs = WashingMachine.getWashPrograms();
        String colour = WashingMachine.getColour();

        System.out.println("Washing Machine Details.....");
        System.out.println("Brand: " + brand);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Model: " + model);
        System.out.println("Capacity: " + capacity);
        System.out.println("Loading Type: " + loading);
        System.out.println("Energy Rating: " + rating);
        System.out.println("Spin Speed: " + spin);
        System.out.println("Wash Programs: " + programs);
        System.out.println("Colour: " + colour);
        System.out.println("Price: ₹" + price);
    }
}