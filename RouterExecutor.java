class RouterExecutor {

    public static void main(String[] router) {

        double price = Router.getPrice();
        String brand = Router.getBrand();
        String manufacturer = Router.getManufacturer();
        String model = Router.getModel();
        String standard = Router.getWirelessStandard();
        String band = Router.getFrequencyBand();
        String speed = Router.getMaxSpeed();
        String antenna = Router.getAntennaCount();
        String ports = Router.getPorts();
        String colour = Router.getColour();

        System.out.println("Router Details..........");
        System.out.println("Brand: " + brand);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Model: " + model);
        System.out.println("Wireless Standard: " + standard);
        System.out.println("Frequency Band: " + band);
        System.out.println("Maximum Speed: " + speed);
        System.out.println("Antenna Count: " + antenna);
        System.out.println("Ports: " + ports);
        System.out.println("Colour: " + colour);
        System.out.println("Price: ₹" + price);
    }
}