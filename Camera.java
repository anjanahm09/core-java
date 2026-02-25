class Camera {

    static String brand;
    static String model;
    static double price;
    static int megapixel;
    static String lensType;
    static boolean isWifiSupported;
    static boolean isVideoSupported;
    static int batteryCapacity;
    static String color;
    static int storageCapacity;

    public static boolean createCamera(String brnd, String mod, double prc, int mp,
                                       String lens, boolean wifi, boolean video,
                                       int battery, String col, int storage) {

        boolean isCameraCreated = false;

        boolean isBrandValid = false;
        boolean isModelValid = false;
        boolean isPriceValid = false;
        boolean isMPValid = false;
        boolean isLensValid = false;
        boolean isWifiValid = false;   
        boolean isVideoValid = false;  
        boolean isBatteryValid = false;
        boolean isColorValid = false;
        boolean isStorageValid = false;

        if (brnd != null && !brnd.isEmpty()) {
            brand = brnd;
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

        if (prc > 0) {
            price = prc;
            isPriceValid = true;
        } else {
            System.out.println("Price not valid");
        }

        if (mp > 0) {
            megapixel = mp;
            isMPValid = true;
        } else {
            System.out.println("Megapixel not valid");
        }

        if (lens != null && !lens.isEmpty()) {
            lensType = lens;
            isLensValid = true;
        } else {
            System.out.println("Lens type not valid");
        }

        isWifiSupported = wifi;
        isVideoSupported = video;

        if (battery > 0) {
            batteryCapacity = battery;
            isBatteryValid = true;
        } else {
            System.out.println("Battery capacity not valid");
        }

        if (col != null && !col.isEmpty()) {
            color = col;
            isColorValid = true;
        } else {
            System.out.println("Color not valid");
        }

        if (storage > 0) {
            storageCapacity = storage;
            isStorageValid = true;
        } else {
            System.out.println("Storage capacity not valid");
        }

        if (isBrandValid && isModelValid && isPriceValid && isMPValid &&
            isLensValid && isBatteryValid && isColorValid && isStorageValid &&
            isWifiValid && isVideoValid) {

            isCameraCreated = true;
        }

        return isCameraCreated;
    }

    public static void getCameraDetails() {
        System.out.println("Fetching Camera Details...........");
        System.out.println("Brand : " + brand);
        System.out.println("Model : " + model);
        System.out.println("Price : " + price);
        System.out.println("Megapixel : " + megapixel);
        System.out.println("Lens Type : " + lensType);
        System.out.println("WiFi Supported : " + isWifiSupported);
        System.out.println("Video Supported : " + isVideoSupported);
        System.out.println("Battery Capacity : " + batteryCapacity + " mAh");
        System.out.println("Color : " + color);
        System.out.println("Storage Capacity : " + storageCapacity + " GB");
    }
}