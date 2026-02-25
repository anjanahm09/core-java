class Lg {

    static String brand;
    static String model;
    static double price;
    static int capacity;              
    static int doors;
    static String color;
    static boolean isInverter;
    static int warranty;              
    static String energyRating;
    static boolean hasFreezer;

    public static boolean createRefrigerator(String br, String mod, double pr,
                                             int cap, int drs, String col,
                                             boolean inverter, int war,
                                             String rating, boolean freezer) {

        boolean isCreated = false;

        boolean isBrandValid = false;
        boolean isModelValid = false;
        boolean isPriceValid = false;
        boolean isCapacityValid = false;
        boolean isDoorsValid = false;
        boolean isColorValid = false;
        boolean isWarrantyValid = false;
        boolean isRatingValid = false;

        if (br != null && !br.isEmpty()) {
            brand = br;
            isBrandValid = true;
        } else {
            System.out.println("Brand not valid");
        }

        if (mod != null && !mod.isEmpty()) {
            model = mod;
            isModelValid = true;
        } else {
            System.out.println("Model not valid");
        }

        if (pr > 0) {
            price = pr;
            isPriceValid = true;
        } else {
            System.out.println("Price not valid");
        }

        if (cap > 0) {
            capacity = cap;
            isCapacityValid = true;
        } else {
            System.out.println("Capacity not valid");
        }

        if (drs > 0) {
            doors = drs;
            isDoorsValid = true;
        } else {
            System.out.println("Doors not valid");
        }

        if (col != null && !col.isEmpty()) {
            color = col;
            isColorValid = true;
        } else {
            System.out.println("Color not valid");
        }

        isInverter = inverter;

        if (war > 0) {
            warranty = war;
            isWarrantyValid = true;
        } else {
            System.out.println("Warranty not valid");
        }

        if (rating != null && !rating.isEmpty()) {
            energyRating = rating;
            isRatingValid = true;
        } else {
            System.out.println("Energy rating not valid");
        }

        hasFreezer = freezer;

        if (isBrandValid && isModelValid && isPriceValid && isCapacityValid &&
            isDoorsValid && isColorValid && isWarrantyValid && isRatingValid) {

            isCreated = true;
        }

        return isCreated;
    }

    public static void getRefrigeratorDetails() {
        System.out.println("Fetching Refrigerator Details...........");
        System.out.println("Brand : " + brand);
        System.out.println("Model : " + model);
        System.out.println("Price : " + price);
        System.out.println("Capacity : " + capacity + " Litres");
        System.out.println("Doors : " + doors);
        System.out.println("Color : " + color);
        System.out.println("Inverter Technology : " + isInverter);
        System.out.println("Warranty : " + warranty + " years");
        System.out.println("Energy Rating : " + energyRating);
        System.out.println("Has Freezer : " + hasFreezer);
    }
}