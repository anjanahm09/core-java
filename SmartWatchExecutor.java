class SmartWatchExecutor {

    public static void main(String[] watch) {

        double price = SmartWatch.getPrice();
        String brand = SmartWatch.getBrand();
        String manufacturer = SmartWatch.getManufacturer();
        String model = SmartWatch.getModel();
        String display = SmartWatch.getDisplayType();
        String size = SmartWatch.getCaseSize();
        String processor = SmartWatch.getProcessor();
        String battery = SmartWatch.getBatteryLife();
        String water = SmartWatch.getWaterResistance();
        String connectivity = SmartWatch.getConnectivity();

        System.out.println("Smart Watch Details...........");
        System.out.println("Brand: " + brand);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Model: " + model);
        System.out.println("Display Type: " + display);
        System.out.println("Case Size: " + size);
        System.out.println("Processor: " + processor);
        System.out.println("Battery Life: " + battery);
        System.out.println("Water Resistance: " + water);
        System.out.println("Connectivity: " + connectivity);
        System.out.println("Price: ₹" + price);
    }
}