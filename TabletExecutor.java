class TabletExecutor {

    public static void main(String[] tab) {

        double price = Tablet.getPrice();
        String brand = Tablet.getBrand();
        String manufacturer = Tablet.getManufacturer();
        String model = Tablet.getModel();
        String display = Tablet.getDisplaySize();
        String resolution = Tablet.getResolution();
        String processor = Tablet.getProcessor();
        String storage = Tablet.getStorage();
        String connectivity = Tablet.getConnectivity();
        String colour = Tablet.getColour();

        System.out.println("Tablet Details............");
        System.out.println("Brand: " + brand);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Model: " + model);
        System.out.println("Display Size: " + display);
        System.out.println("Resolution: " + resolution);
        System.out.println("Processor: " + processor);
        System.out.println("Storage: " + storage);
        System.out.println("Connectivity: " + connectivity);
        System.out.println("Colour: " + colour);
        System.out.println("Price: ₹" + price);
    }
}