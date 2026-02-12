class SmartphoneExecutor {

    public static void main(String[] phone) {

        double price = Smartphone.getPrice();
        String brand = Smartphone.getBrand();
        String manufacturer = Smartphone.getManufacturer();
        String model = Smartphone.getModel();
        String display = Smartphone.getDisplay();
        String processor = Smartphone.getProcessor();
        String ram = Smartphone.getRAM();
        String storage = Smartphone.getStorage();
        String camera = Smartphone.getCamera();
        String battery = Smartphone.getBattery();

        System.out.println("Smartphone Details..........");
        System.out.println("Brand: " + brand);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Model: " + model);
        System.out.println("Display: " + display);
        System.out.println("Processor: " + processor);
        System.out.println("RAM: " + ram);
        System.out.println("Storage: " + storage);
        System.out.println("Camera: " + camera);
        System.out.println("Battery: " + battery);
        System.out.println("Price: ₹" + price);
    }
}