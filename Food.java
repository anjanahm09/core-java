class Food {

    static String foodName;
    static String cuisineType;
    static double price;
    static boolean isVeg;
    static int calories;

    public static boolean createFood(String name, String cuisine, double pr,
                                     boolean veg, int cal) {

        boolean isFoodCreated = false;

        boolean isNameValid = false;
        boolean isCuisineValid = false;
        boolean isPriceValid = false;
        boolean isCaloriesValid = false;

        if (name != null && !name.isEmpty()) {
            foodName = name;
            isNameValid = true;
        } else {
            System.out.println("Food name not valid");
        }

        if (cuisine != null && !cuisine.isEmpty()) {
            cuisineType = cuisine;
            isCuisineValid = true;
        } else {
            System.out.println("Cuisine type not valid");
        }

        if (pr > 0) {
            price = pr;
            isPriceValid = true;
        } else {
            System.out.println("Price not valid");
        }

        isVeg = veg;

        if (cal > 0) {
            calories = cal;
            isCaloriesValid = true;
        } else {
            System.out.println("Calories not valid");
        }

        if (isNameValid && isCuisineValid && isPriceValid && isCaloriesValid) {
            isFoodCreated = true;
        }

        return isFoodCreated;
    }

    public static void getFoodDetails() {
        System.out.println("Fetching Food Details...........");
        System.out.println("Food Name : " + foodName);
        System.out.println("Cuisine Type : " + cuisineType);
        System.out.println("Price : " + price);
        System.out.println("Is Veg : " + isVeg);
        System.out.println("Calories : " + calories);
    }
}