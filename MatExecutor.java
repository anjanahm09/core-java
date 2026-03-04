class MatExecutor {

    public static void main(String[] args) {

        Mat mat = new Mat();

        mat.type = "Yoga";
        String type = mat.type;

        mat.length = 6.0;
        double length = mat.length;

        mat.isFoldable = true;
        boolean isFoldable = mat.isFoldable;

        mat.width = 2.0;
        double width = mat.width;

        mat.color = "Blue";
        String color = mat.color;

        mat.price = 999.99;
        double price = mat.price;

        mat.material = "Rubber";
        String material = mat.material;

        mat.isWaterproof = true;
        boolean isWaterproof = mat.isWaterproof;

        System.out.println("Type is : " + type);
System.out.println("Length is : " + length);
System.out.println("Is foldable : " + isFoldable);
System.out.println("Width is : " + width);
System.out.println("Color is : " + color);
System.out.println("Price is : " + price);
System.out.println("Material is : " + material);
System.out.println("Is waterproof : " + isWaterproof);
System.out.println("Mat details printed");
    }
}