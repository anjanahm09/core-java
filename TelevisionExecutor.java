class TelevisionExecutor {

    public static void main(String[] tv) {

        double price = Television.getPrice();
        String brand = Television.getBrand();
        String manufacturer = Television.getManufacturer();
        String model = Television.getModel();
        String screenSize = Television.getScreenSize();
        String resolution = Television.getResolution();
        String displayType = Television.getDisplayType();
        String refreshRate = Television.getRefreshRate();
        String os = Television.getOperatingSystem();
        String connectivity = Television.getConnectivity();

        System.out.println("Television Details........");
        System.out.println("Brand: " + brand);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Model: " + model);
        System.out.println("Screen Size: " + screenSize);
        System.out.println("Resolution: " + resolution);
        System.out.println("Display Type: " + displayType);
        System.out.println("Refresh Rate: " + refreshRate);
        System.out.println("Operating System: " + os);
        System.out.println("Connectivity: " + connectivity);
        System.out.println("Price: ₹" + price);
    }
}