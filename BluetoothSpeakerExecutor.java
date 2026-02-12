class BluetoothSpeakerExecutor {

    public static void main(String[] speaker) {

        double price = BluetoothSpeaker.getPrice();
        String brand = BluetoothSpeaker.getBrand();
        String manufacturer = BluetoothSpeaker.getManufacturer();
        String model = BluetoothSpeaker.getModel();
        String power = BluetoothSpeaker.getOutputPower();
        String battery = BluetoothSpeaker.getBatteryLife();
        String bluetooth = BluetoothSpeaker.getBluetoothVersion();
        String water = BluetoothSpeaker.getWaterResistance();
        String charging = BluetoothSpeaker.getChargingTime();
        String colour = BluetoothSpeaker.getColour();

        System.out.println("Bluetooth Speaker Details..........");
        System.out.println("Brand: " + brand);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Model: " + model);
        System.out.println("Output Power: " + power);
        System.out.println("Battery Life: " + battery);
        System.out.println("Bluetooth Version: " + bluetooth);
        System.out.println("Water Resistance: " + water);
        System.out.println("Charging Time: " + charging);
        System.out.println("Colour: " + colour);
        System.out.println("Price: ₹" + price);
    }
}