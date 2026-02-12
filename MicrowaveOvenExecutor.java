class MicrowaveOvenExecutor {

    public static void main(String[] oven) {

        double price = MicrowaveOven.getPrice();
        String brand = MicrowaveOven.getBrand();
        String manufacturer = MicrowaveOven.getManufacturer();
        String model = MicrowaveOven.getModel();
        String capacity = MicrowaveOven.getCapacity();
        String type = MicrowaveOven.getOvenType();
        String power = MicrowaveOven.getPowerOutput();
        String control = MicrowaveOven.getControlType();
        String menus = MicrowaveOven.getAutoCookMenus();
        String colour = MicrowaveOven.getColour();

        System.out.println("Microwave Oven Details.....");
        System.out.println("Brand: " + brand);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Model: " + model);
        System.out.println("Capacity: " + capacity);
        System.out.println("Oven Type: " + type);
        System.out.println("Power Output: " + power);
        System.out.println("Control Type: " + control);
        System.out.println("Auto Cook Menus: " + menus);
        System.out.println("Colour: " + colour);
        System.out.println("Price: ₹" + price);
    }
}