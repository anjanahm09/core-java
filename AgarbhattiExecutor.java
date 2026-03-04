class AgarbhattiExecutor {

    public static void main(String[] args) {

        Agarbhatti agar = new Agarbhatti();

        agar.fragrance = "Rose";
        String fragrance = agar.fragrance;

        agar.sticksCount = 20;
        int sticksCount = agar.sticksCount;

        agar.isNatural = true;
        boolean isNatural = agar.isNatural;

        agar.price = 60.00;
        double price = agar.price;

        agar.brand = "Cycle";
        String brand = agar.brand;

        agar.manufacturingDate = "01-03-2025";
        String manufacturingDate = agar.manufacturingDate;

        agar.expiryDate = "01-03-2027";
        String expiryDate = agar.expiryDate;

        agar.isLongLasting = true;
        boolean isLongLasting = agar.isLongLasting;

        System.out.println("Fragrance is : " + fragrance);
System.out.println("Sticks count is : " + sticksCount);
System.out.println("Is natural : " + isNatural);
System.out.println("Price is : " + price);
System.out.println("Brand is : " + brand);
System.out.println("Manufacturing date is : " + manufacturingDate);
System.out.println("Expiry date is : " + expiryDate);
System.out.println("Is long lasting : " + isLongLasting);
System.out.println("Agarbhatti details printed");
    }
}