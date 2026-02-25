class Forever24 {

    static String brand;
    static String clothType;
    static String gender;
    static String size;
    static String color;
    static double price;
    static String material;
    static String pattern;
    static boolean isAvailable;
    static int stock;
    static String season;
    static String countryOfOrigin;

    public static boolean createCloth(String br, String type, String gen, String sz,
                                      String col, double pr, String mat, String pat,
                                      boolean avail, int stk, String sea, String country) {

        boolean isClothCreated = false;

        boolean isBrandValid = false;
        boolean isTypeValid = false;
        boolean isGenderValid = false;
        boolean isSizeValid = false;
        boolean isColorValid = false;
        boolean isPriceValid = false;
        boolean isMaterialValid = false;
        boolean isPatternValid = false;
        boolean isStockValid = false;
        boolean isSeasonValid = false;
        boolean isCountryValid = false;

        if (br != null && !br.isEmpty()) {
            brand = br;
            isBrandValid = true;
        } else {
            System.out.println("Brand not valid");
        }

        if (type != null && !type.isEmpty()) {
            clothType = type;
            isTypeValid = true;
        } else {
            System.out.println("Cloth type not valid");
        }

        if (gen != null && !gen.isEmpty()) {
            gender = gen;
            isGenderValid = true;
        } else {
            System.out.println("Gender not valid");
        }

        if (sz != null && !sz.isEmpty()) {
            size = sz;
            isSizeValid = true;
        } else {
            System.out.println("Size not valid");
        }

        if (col != null && !col.isEmpty()) {
            color = col;
            isColorValid = true;
        } else {
            System.out.println("Color not valid");
        }

        if (pr > 0) {
            price = pr;
            isPriceValid = true;
        } else {
            System.out.println("Price not valid");
        }

        if (mat != null && !mat.isEmpty()) {
            material = mat;
            isMaterialValid = true;
        } else {
            System.out.println("Material not valid");
        }

        if (pat != null && !pat.isEmpty()) {
            pattern = pat;
            isPatternValid = true;
        } else {
            System.out.println("Pattern not valid");
        }

        isAvailable = avail;

        if (stk >= 0) {
            stock = stk;
            isStockValid = true;
        } else {
            System.out.println("Stock not valid");
        }

        if (sea != null && !sea.isEmpty()) {
            season = sea;
            isSeasonValid = true;
        } else {
            System.out.println("Season not valid");
        }

        if (country != null && !country.isEmpty()) {
            countryOfOrigin = country;
            isCountryValid = true;
        } else {
            System.out.println("Country not valid");
        }

        if (isBrandValid && isTypeValid && isGenderValid && isSizeValid &&
            isColorValid && isPriceValid && isMaterialValid && isPatternValid &&
            isStockValid && isSeasonValid && isCountryValid) {

            isClothCreated = true;
        }

        return isClothCreated;
    }

    public static void getCloth() {
        System.out.println("Fetching Cloth Details...........");
        System.out.println("Brand : " + brand);
        System.out.println("Cloth Type : " + clothType);
        System.out.println("Gender : " + gender);
        System.out.println("Size : " + size);
        System.out.println("Color : " + color);
        System.out.println("Price : " + price);
        System.out.println("Material : " + material);
        System.out.println("Pattern : " + pattern);
        System.out.println("Available : " + isAvailable);
        System.out.println("Stock : " + stock);
        System.out.println("Season : " + season);
        System.out.println("Country of Origin : " + countryOfOrigin);
    }
}