class GamingConsoleExecutor {

    public static void main(String[] console) {

        double price = GamingConsole.getPrice();
        String brand = GamingConsole.getBrand();
        String manufacturer = GamingConsole.getManufacturer();
        String model = GamingConsole.getModel();
        String processor = GamingConsole.getProcessor();
        String gpu = GamingConsole.getGPU();
        String storage = GamingConsole.getStorage();
        String resolution = GamingConsole.getResolutionSupport();
        String connectivity = GamingConsole.getConnectivity();
        String colour = GamingConsole.getColour();

        System.out.println("Gaming Console Details..........");
        System.out.println("Brand: " + brand);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Model: " + model);
        System.out.println("Processor: " + processor);
        System.out.println("GPU: " + gpu);
        System.out.println("Storage: " + storage);
        System.out.println("Resolution Support: " + resolution);
        System.out.println("Connectivity: " + connectivity);
        System.out.println("Colour: " + colour);
        System.out.println("Price: ₹" + price);
    }
}