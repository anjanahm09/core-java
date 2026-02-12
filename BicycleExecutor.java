class BicycleExecutor {

    public static void main(String[] cycle) {

        double price = Bicycle.getPrice();
        String brand = Bicycle.getBrand();
        String manufacturer = Bicycle.getManufacturer();
        String type = Bicycle.getType();
        String frame = Bicycle.getFrameMaterial();
        String gear = Bicycle.getGearSystem();
        String brake = Bicycle.getBrakeType();
        String wheel = Bicycle.getWheelSize();
        String suspension = Bicycle.getSuspension();

        System.out.println("Bicycle Details...........");
        System.out.println("Brand: " + brand);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Type: " + type);
        System.out.println("Frame Material: " + frame);
        System.out.println("Gear System: " + gear);
        System.out.println("Brake Type: " + brake);
        System.out.println("Wheel Size: " + wheel);
        System.out.println("Suspension: " + suspension);
        System.out.println("Price: ₹" + price);
    }
}