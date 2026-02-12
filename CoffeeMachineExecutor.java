class CoffeeMachineExecutor {

    public static void main(String[] coffee) {

        double price = CoffeeMachine.getPrice();
        String brand = CoffeeMachine.getBrand();
        String manufacturer = CoffeeMachine.getManufacturer();
        String capacity = CoffeeMachine.getCapacity();
        String pressure = CoffeeMachine.getPressure();
        String type = CoffeeMachine.getCoffeeType();
        String grinder = CoffeeMachine.getGrinderType();
        String panel = CoffeeMachine.getControlPanel();
        String material = CoffeeMachine.getMaterial();

        System.out.println("Coffee Machine Details..........");
        System.out.println("Brand: " + brand);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Water Tank Capacity: " + capacity);
        System.out.println("Pump Pressure: " + pressure);
        System.out.println("Coffee Type: " + type);
        System.out.println("Grinder Type: " + grinder);
        System.out.println("Control Panel: " + panel);
        System.out.println("Material: " + material);
        System.out.println("Price: ₹" + price);
    }
}