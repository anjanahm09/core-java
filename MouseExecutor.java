class MouseExecutor {

    public static void main(String[] mouse) {

        double price = Mouse.getPrice();
        String brand = Mouse.getBrand();
        String manufacturer = Mouse.getManufacturer();
        String model = Mouse.getModel();
        String dpi = Mouse.getDPI();
        String connectivity = Mouse.getConnectivity();
        String buttons = Mouse.getButtonCount();
        String lighting = Mouse.getLighting();
        String weight = Mouse.getWeight();

        System.out.println("Mouse Details.........");
        System.out.println("Brand: " + brand);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Model: " + model);
        System.out.println("DPI: " + dpi);
        System.out.println("Connectivity: " + connectivity);
        System.out.println("Button Count: " + buttons);
        System.out.println("Lighting: " + lighting);
        System.out.println("Weight: " + weight);
        System.out.println("Price: ₹" + price);
    }
}