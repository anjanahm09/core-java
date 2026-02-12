class WaterPurifierExecutor {

    public static void main(String[] purifier) {

        double price = WaterPurifier.getPrice();
        String brand = WaterPurifier.getBrand();
        String manufacturer = WaterPurifier.getManufacturer();
        String tech = WaterPurifier.getPurificationTechnology();
        String capacity = WaterPurifier.getStorageCapacity();
        String install = WaterPurifier.getInstallationType();
        String tds = WaterPurifier.getTDSControl();
        String filter = WaterPurifier.getFilterLife();
        String material = WaterPurifier.getMaterial();

        System.out.println("Water Purifier Details..........");
        System.out.println("Brand: " + brand);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Purification Technology: " + tech);
        System.out.println("Storage Capacity: " + capacity);
        System.out.println("Installation Type: " + install);
        System.out.println("TDS Control: " + tds);
        System.out.println("Filter Life: " + filter);
        System.out.println("Material: " + material);
        System.out.println("Price: ₹" + price);
    }
}