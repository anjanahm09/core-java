class ColinExecutor {

    public static void main(String[] args) {

        Colin colin = new Colin();

        colin.brand = "ColinBlue";
        String brand = colin.brand;

        colin.price = 95.5;
        double price = colin.price;

        colin.isLiquid = true;
        boolean isLiquid = colin.isLiquid;

        colin.quantity = 500;
        int quantity = colin.quantity;

        colin.color = "Blue";
        String color = colin.color;

        colin.isAntibacterial = true;
        boolean isAntibacterial = colin.isAntibacterial;

        colin.manufacturingDate = "01-01-2025";
        String manufacturingDate = colin.manufacturingDate;

        colin.expiryDate = "01-01-2027";
        String expiryDate = colin.expiryDate;

        System.out.println("The brand is : " + brand);
System.out.println("The price is : " + price);
System.out.println("Is liquid : " + isLiquid);
System.out.println("Quantity is : " + quantity);
System.out.println("Color is : " + color);
System.out.println("Is antibacterial : " + isAntibacterial);
System.out.println("Manufacturing date is : " + manufacturingDate);
System.out.println("Expiry date is : " + expiryDate);
System.out.println("Colin details printed");
    }
}