class GamingChairExecutor {

    public static void main(String[] chair) {

        double price = GamingChair.getPrice();
        String brand = GamingChair.getBrand();
        String manufacturer = GamingChair.getManufacturer();
        String material = GamingChair.getMaterial();
        String capacity = GamingChair.getWeightCapacity();
        String armrest = GamingChair.getAdjustableArmrest();
        String recline = GamingChair.getReclineAngle();
        String headrest = GamingChair.getHeadrest();
        String colour = GamingChair.getColour();

        System.out.println("Gaming Chair Details..........");
        System.out.println("Brand: " + brand);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Material: " + material);
        System.out.println("Weight Capacity: " + capacity);
        System.out.println("Adjustable Armrest: " + armrest);
        System.out.println("Recline Angle: " + recline);
        System.out.println("Headrest: " + headrest);
        System.out.println("Colour: " + colour);
        System.out.println("Price: ₹" + price);
    }
}