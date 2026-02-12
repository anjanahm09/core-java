class AirFryerExecutor {

    public static void main(String[] fryer) {

        double price = AirFryer.getPrice();
        String brand = AirFryer.getBrand();
        String manufacturer = AirFryer.getManufacturer();
        String capacity = AirFryer.getCapacity();
        String power = AirFryer.getPower();
        String temp = AirFryer.getTemperatureRange();
        String control = AirFryer.getControlType();
        String preset = AirFryer.getPresetPrograms();
        String material = AirFryer.getMaterial();

        System.out.println("Air Fryer Details.........");
        System.out.println("Brand: " + brand);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Capacity: " + capacity);
        System.out.println("Power: " + power);
        System.out.println("Temperature Range: " + temp);
        System.out.println("Control Type: " + control);
        System.out.println("Preset Programs: " + preset);
        System.out.println("Material: " + material);
        System.out.println("Price: ₹" + price);
    }
}