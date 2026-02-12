class PowerBankExecutor {

    public static void main(String[] power) {

        double price = PowerBank.getPrice();
        String brand = PowerBank.getBrand();
        String manufacturer = PowerBank.getManufacturer();
        String capacity = PowerBank.getCapacity();
        String ports = PowerBank.getOutputPorts();
        String fastCharge = PowerBank.getFastCharging();
        String input = PowerBank.getInputType();
        String weight = PowerBank.getWeight();
        String colour = PowerBank.getColour();

        System.out.println("Power Bank Details...........");
        System.out.println("Brand: " + brand);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Capacity: " + capacity);
        System.out.println("Output Ports: " + ports);
        System.out.println("Fast Charging: " + fastCharge);
        System.out.println("Input Type: " + input);
        System.out.println("Weight: " + weight);
        System.out.println("Colour: " + colour);
        System.out.println("Price: ₹" + price);
    }
}