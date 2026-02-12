class SmartTVExecutor {

    public static void main(String[] tv) {

        double price = SmartTV.getPrice();
        String brand = SmartTV.getBrand();
        String manufacturer = SmartTV.getManufacturer();
        String size = SmartTV.getScreenSize();
        String resolution = SmartTV.getResolution();
        String display = SmartTV.getDisplayType();
        String os = SmartTV.getOperatingSystem();
        String refresh = SmartTV.getRefreshRate();
        String audio = SmartTV.getAudioOutput();
        String connectivity = SmartTV.getConnectivity();

        System.out.println("Smart TV Details..........");
        System.out.println("Brand: " + brand);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Screen Size: " + size);
        System.out.println("Resolution: " + resolution);
        System.out.println("Display Type: " + display);
        System.out.println("Operating System: " + os);
        System.out.println("Refresh Rate: " + refresh);
        System.out.println("Audio Output: " + audio);
        System.out.println("Connectivity: " + connectivity);
        System.out.println("Price: ₹" + price);
    }
}