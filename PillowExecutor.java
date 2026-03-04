class PillowExecutor {

    public static void main(String[] args) {

        Pillow pillow = new Pillow();

        pillow.color = "White";
        String color = pillow.color;

        pillow.material = "Cotton";
        String material = pillow.material;

        pillow.isSoft = true;
        boolean isSoft = pillow.isSoft;

        pillow.price = 799.99;
        double price = pillow.price;

        pillow.size = "Medium";
        String size = pillow.size;

        pillow.brand = "SleepWell";
        String brand = pillow.brand;

        pillow.isWashable = true;
        boolean isWashable = pillow.isWashable;

        pillow.weight = 2;
        int weight = pillow.weight;

        System.out.println("Color is : " + color);
System.out.println("Material is : " + material);
System.out.println("Is soft : " + isSoft);
System.out.println("Price is : " + price);
System.out.println("Size is : " + size);
System.out.println("Brand is : " + brand);
System.out.println("Is washable : " + isWashable);
System.out.println("Weight is : " + weight);
System.out.println("Pillow details printed");
    }
}