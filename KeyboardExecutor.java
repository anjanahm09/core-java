class KeyboardExecutor {

    public static void main(String[] key) {

        double price = Keyboard.getPrice();
        String brand = Keyboard.getBrand();
        String manufacturer = Keyboard.getManufacturer();
        String type = Keyboard.getKeyboardType();
        String switchType = Keyboard.getSwitchType();
        String connectivity = Keyboard.getConnectivity();
        String backlight = Keyboard.getBacklight();
        String keyCount = Keyboard.getKeyCount();
        String colour = Keyboard.getColour();

        System.out.println("Keyboard Details.............");
        System.out.println("Brand: " + brand);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Keyboard Type: " + type);
        System.out.println("Switch Type: " + switchType);
        System.out.println("Connectivity: " + connectivity);
        System.out.println("Backlight: " + backlight);
        System.out.println("Key Count: " + keyCount);
        System.out.println("Colour: " + colour);
        System.out.println("Price: ₹" + price);
    }
}