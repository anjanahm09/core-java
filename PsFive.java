class PsFive {

    static String brand;
    static String model;
    static double price;
    static int storage;              
    static boolean isDigitalEdition;
    static int controllers;
    static String color;
    static int warranty;             

    public static boolean createPsFive(String br, String mod, double pr,
                                       int stor, boolean digital,
                                       int ctrl, String col, int war) {

        boolean isCreated = false;

        boolean isBrandValid = false;
        boolean isModelValid = false;
        boolean isPriceValid = false;
        boolean isStorageValid = false;
        boolean isControllersValid = false;
        boolean isColorValid = false;
        boolean isWarrantyValid = false;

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

        if (stor > 0) {
            storage = stor;
            isStorageValid = true;
        } else {
            System.out.println("Storage not valid");
        }

        isDigitalEdition = digital;

        if (ctrl > 0) {
            controllers = ctrl;
            isControllersValid = true;
        } else {
            System.out.println("Controllers count not valid");
        }

        if (col != null && !col.isEmpty()) {
            color = col;
            isColorValid = true;
        } else {
            System.out.println("Color not valid");
        }

        if (war > 0) {
            warranty = war;
            isWarrantyValid = true;
        } else {
            System.out.println("Warranty not valid");
        }

        if (isBrandValid && isModelValid && isPriceValid && isStorageValid &&
            isControllersValid && isColorValid && isWarrantyValid) {
            isCreated = true;
        }

        return isCreated;
    }

    public static void getPsFiveDetails() {
        System.out.println("Fetching PS5 Details...........");
        System.out.println("Brand : " + brand);
        System.out.println("Model : " + model);
        System.out.println("Price : " + price);
        System.out.println("Storage : " + storage + " GB");
        System.out.println("Digital Edition : " + isDigitalEdition);
        System.out.println("Controllers : " + controllers);
        System.out.println("Color : " + color);
        System.out.println("Warranty : " + warranty + " years");
    }
}