class MysoreSandalSoapExecutor {

    public static void main(String[] args) {

        MysoreSandalSoap soap = new MysoreSandalSoap();

        soap.fragrance = "Sandalwood";
        String fragrance = soap.fragrance;

        soap.weight = 125;
        int weight = soap.weight;

        soap.isHerbal = true;
        boolean isHerbal = soap.isHerbal;

        soap.price = 45.75;
        double price = soap.price;

        soap.manufacturingDate = "01-02-2025";
        String manufacturingDate = soap.manufacturingDate;

        soap.expiryDate = "01-02-2028";
        String expiryDate = soap.expiryDate;

        soap.brandOwner = "KSDL";
        String brandOwner = soap.brandOwner;

        soap.isExported = true;
        boolean isExported = soap.isExported;

        System.out.println("Fragrance is : " + fragrance);
System.out.println("Weight is : " + weight);
System.out.println("Is herbal : " + isHerbal);
System.out.println("Price is : " + price);
System.out.println("Manufacturing date is : " + manufacturingDate);
System.out.println("Expiry date is : " + expiryDate);
System.out.println("Brand owner is : " + brandOwner);
System.out.println("Is exported : " + isExported);
System.out.println("Soap details printed");
    }
}