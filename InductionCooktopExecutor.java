class InductionCooktopExecutor {

    public static void main(String[] cooktop) {

        double price = InductionCooktop.getPrice();
        String brand = InductionCooktop.getBrand();
        String manufacturer = InductionCooktop.getManufacturer();
        String power = InductionCooktop.getPowerConsumption();
        String voltage = InductionCooktop.getVoltage();
        String control = InductionCooktop.getControlType();
        String presets = InductionCooktop.getPresetMenus();
        String timer = InductionCooktop.getTimer();
        String material = InductionCooktop.getMaterial();

        System.out.println("Induction Cooktop Details...........");
        System.out.println("Brand: " + brand);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Power Consumption: " + power);
        System.out.println("Voltage: " + voltage);
        System.out.println("Control Type: " + control);
        System.out.println("Preset Menus: " + presets);
        System.out.println("Timer: " + timer);
        System.out.println("Material: " + material);
        System.out.println("Price: ₹" + price);
    }
}