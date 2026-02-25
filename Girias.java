class Girias {

    static String brand;
    static String model;
    static double price;
    static int capacity;            
    static String type;             
    static String color;
    static int warranty;            
    static boolean isFrontLoad;
    static boolean isInverterSupported;
    static int spinSpeed;           

    public static boolean createWashingMachine(String br, String mod, double pr,
                                                int cap, String typ, String col,
                                                int war, boolean frontLoad,
                                                boolean inverter, int speed) {

        boolean isCreated = false;

        boolean isBrandValid = false;
        boolean isModelValid = false;
        boolean isPriceValid = false;
        boolean isCapacityValid = false;
        boolean isTypeValid = false;
        boolean isColorValid = false;
        boolean isWarrantyValid = false;
        boolean isSpeedValid = false;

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

        if (typ != null && !typ.isEmpty()) {
            type = typ;
            isTypeValid = true;
        } else {
            System.out.println("Type not valid");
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

        isFrontLoad = frontLoad;
        isInverterSupported = inverter;

        if (speed > 0) {
            spinSpeed = speed;
            isSpeedValid = true;
        } else {
            System.out.println("Spin speed not valid");
        }

        if (isBrandValid && isModelValid && isPriceValid && isCapacityValid &&
            isTypeValid && isColorValid && isWarrantyValid && isSpeedValid) {
            isCreated = true;
        }

        return isCreated;
    }

    public static void getWashingMachineDetails() {
        System.out.println("Fetching Washing Machine Details...........");
        System.out.println("Brand : " + brand);
        System.out.println("Model : " + model);
        System.out.println("Price : " + price);
        System.out.println("Capacity : " + capacity + " Kg");
        System.out.println("Type : " + type);
        System.out.println("Color : " + color);
        System.out.println("Warranty : " + warranty + " years");
        System.out.println("Front Load : " + isFrontLoad);
        System.out.println("Inverter Supported : " + isInverterSupported);
        System.out.println("Spin Speed : " + spinSpeed + " RPM");
    }
}