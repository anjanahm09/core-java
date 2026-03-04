class SanitizerExecutor {

    public static void main(String[] args) {

        Sanitizer sanitizer = new Sanitizer();

        sanitizer.brand = "Dettol";
        String brand = sanitizer.brand;

        sanitizer.quantity = 500;
        int quantity = sanitizer.quantity;

        sanitizer.isAlcoholBased = true;
        boolean isAlcoholBased = sanitizer.isAlcoholBased;

        sanitizer.price = 120.50;
        double price = sanitizer.price;

        sanitizer.manufacturingDate = "01-01-2025";
        String manufacturingDate = sanitizer.manufacturingDate;

        sanitizer.expiryDate = "01-01-2027";
        String expiryDate = sanitizer.expiryDate;

        sanitizer.isGel = true;
        boolean isGel = sanitizer.isGel;

        sanitizer.fragrance = "Lemon";
        String fragrance = sanitizer.fragrance;

        System.out.println("Brand is : " + brand);
System.out.println("Quantity is : " + quantity);
System.out.println("Is alcohol based : " + isAlcoholBased);
System.out.println("Price is : " + price);
System.out.println("Manufacturing date is : " + manufacturingDate);
System.out.println("Expiry date is : " + expiryDate);
System.out.println("Is gel type : " + isGel);
System.out.println("Fragrance is : " + fragrance);
System.out.println("Sanitizer details printed");
    }
}