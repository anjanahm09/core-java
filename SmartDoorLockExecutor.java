class SmartDoorLockExecutor {

    public static void main(String[] lock) {

        double price = SmartDoorLock.getPrice();
        String brand = SmartDoorLock.getBrand();
        String manufacturer = SmartDoorLock.getManufacturer();
        String unlock = SmartDoorLock.getUnlockMethods();
        String fingerprint = SmartDoorLock.getFingerprintCapacity();
        String material = SmartDoorLock.getMaterial();
        String battery = SmartDoorLock.getBatteryType();
        String connectivity = SmartDoorLock.getConnectivity();
        String thickness = SmartDoorLock.getDoorThicknessSupport();

        System.out.println("Smart Door Lock Details............");
        System.out.println("Brand: " + brand);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Unlock Methods: " + unlock);
        System.out.println("Fingerprint Capacity: " + fingerprint);
        System.out.println("Material: " + material);
        System.out.println("Battery Type: " + battery);
        System.out.println("Connectivity: " + connectivity);
        System.out.println("Door Thickness Support: " + thickness);
        System.out.println("Price: ₹" + price);
    }
}