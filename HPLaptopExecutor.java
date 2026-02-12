class HPLaptopExecutor {

    public static void main(String[] laptop) {

        double price = HPLaptop.getPrice();
        String brand = HPLaptop.getBrand();
        String manufacturer = HPLaptop.getManufacturer();
        String series = HPLaptop.getSeries();
        String colour = HPLaptop.getColour();
        String formFactor = HPLaptop.getFormFactor();
        String screenSize = HPLaptop.getScreenSize();
        String resolution = HPLaptop.getScreenResolution();
        String processorType = HPLaptop.getProcessorType();
        double processorSpeed = HPLaptop.getProcessorSpeed();
        int maxMemory = HPLaptop.getMaximumMemorySupported();
        String hardDrive = HPLaptop.getHardDriveSize();

        System.out.println("----- HP Laptop Details -----");
        System.out.println("Brand: " + brand);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Series: " + series);
        System.out.println("Colour: " + colour);
        System.out.println("Form Factor: " + formFactor);
        System.out.println("Screen Size: " + screenSize);
        System.out.println("Screen Resolution: " + resolution);
        System.out.println("Processor Type: " + processorType);
        System.out.println("Processor Speed: " + processorSpeed + " GHz");
        System.out.println("Maximum Memory Supported: " + maxMemory + " GB");
        System.out.println("Hard Drive Size: " + hardDrive);
        System.out.println("Price: ₹" + price);
    }
}