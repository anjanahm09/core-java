class HeadphonesExecutor {

    public static void main(String[] headphones) {

        double price = Headphones.getPrice();
        String brand = Headphones.getBrand();
        String manufacturer = Headphones.getManufacturer();
        String model = Headphones.getModel();
        String type = Headphones.getType();
        String anc = Headphones.getNoiseCancellation();
        String battery = Headphones.getBatteryLife();
        String bluetooth = Headphones.getBluetoothVersion();
        String charging = Headphones.getChargingTime();
        String colour = Headphones.getColour();

        System.out.println("Headphones Details...........");
        System.out.println("Brand: " + brand);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Model: " + model);
        System.out.println("Type: " + type);
        System.out.println("Noise Cancellation: " + anc);
        System.out.println("Battery Life: " + battery);
        System.out.println("Bluetooth Version: " + bluetooth);
        System.out.println("Charging Time: " + charging);
        System.out.println("Colour: " + colour);
        System.out.println("Price: ₹" + price);
    }
}