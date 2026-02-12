class PrinterExecutor {

    public static void main(String[] printer) {

        double price = Printer.getPrice();
        String brand = Printer.getBrand();
        String manufacturer = Printer.getManufacturer();
        String model = Printer.getModel();
        String type = Printer.getPrinterType();
        String technology = Printer.getPrintTechnology();
        String resolution = Printer.getPrintResolution();
        String speed = Printer.getPrintSpeed();
        String connectivity = Printer.getConnectivity();
        String colour = Printer.getColour();

        System.out.println("Printer Details..........");
        System.out.println("Brand: " + brand);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Model: " + model);
        System.out.println("Printer Type: " + type);
        System.out.println("Print Technology: " + technology);
        System.out.println("Print Resolution: " + resolution);
        System.out.println("Print Speed: " + speed);
        System.out.println("Connectivity: " + connectivity);
        System.out.println("Colour: " + colour);
        System.out.println("Price: ₹" + price);
    }
}