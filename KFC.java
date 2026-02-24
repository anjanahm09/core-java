class KFC {

    public static double search(String foodName) {

        double price = 0.0;

        if (foodName == "Zinger Burger") {
            price = 190.00;
            return price;
        }
        else if (foodName == "Chicken Bucket 6 pcs") {
            price = 420.00;
            return price;
        }
        else if (foodName == "Chicken Bucket 12 pcs") {
            price = 780.00;
            return price;
        }
        else if (foodName == "Hot Wings 4 pcs") {
            price = 160.00;
            return price;
        }
        else if (foodName == "Hot Wings 8 pcs") {
            price = 300.00;
            return price;
        }
        else if (foodName == "Chicken Popcorn Regular") {
            price = 120.00;
            return price;
        }
        else if (foodName == "Chicken Popcorn Large") {
            price = 180.00;
            return price;
        }
        else if (foodName == "Veg Zinger Burger") {
            price = 150.00;
            return price;
        }
        else if (foodName == "Chicken Roll") {
            price = 140.00;
            return price;
        }
        else if (foodName == "Veg Roll") {
            price = 110.00;
            return price;
        }
        else if (foodName == "French Fries Regular") {
            price = 90.00;
            return price;
        }
        else if (foodName == "French Fries Large") {
            price = 130.00;
            return price;
        }
        else if (foodName == "Krushers Chocolate") {
            price = 140.00;
            return price;
        }
        else if (foodName == "Krushers Oreo") {
            price = 150.00;
            return price;
        }
        else if (foodName == "Pepsi") {
            price = 60.00;
            return price;
        }
        else if (foodName == "7Up") {
            price = 60.00;
            return price;
        }
        else if (foodName == "Chicken Strips 3 pcs") {
            price = 170.00;
            return price;
        }
        else if (foodName == "Chicken Strips 5 pcs") {
            price = 260.00;
            return price;
        }
        else if (foodName == "Rice Bowl Chicken") {
            price = 130.00;
            return price;
        }
        else if (foodName == "Rice Bowl Veg") {
            price = 100.00;
            return price;
        }
        else if (foodName == "Chocolate Lava Cake") {
            price = 110.00;
            return price;
        }
        else if (foodName == "Brownie") {
            price = 90.00;
            return price;
        }
        else if (foodName == "Chicken Meal Combo") {
            price = 320.00;
            return price;
        }
        else if (foodName == "Family Feast") {
            price = 950.00;
            return price;
        }
        else if (foodName == "Mini Bucket") {
            price = 280.00;
            return price;
        }
        else {
            System.out.println("Food not found!");
        }

        return price;
    }


    public static double search(String foodName, int quantity) {

        double price = 0.0;

        if (foodName == "Zinger Burger") {
            price = 190.00 * quantity;
            return price;
        }
        else if (foodName == "Chicken Bucket 6 pcs") {
            price = 420.00 * quantity;
            return price;
        }
        else if (foodName == "Chicken Bucket 12 pcs") {
            price = 780.00 * quantity;
            return price;
        }
        else if (foodName == "Hot Wings 4 pcs") {
            price = 160.00 * quantity;
            return price;
        }
        else if (foodName == "Hot Wings 8 pcs") {
            price = 300.00 * quantity;
            return price;
        }
        else if (foodName == "Chicken Popcorn Regular") {
            price = 120.00 * quantity;
            return price;
        }
        else if (foodName == "Chicken Popcorn Large") {
            price = 180.00 * quantity;
            return price;
        }
        else if (foodName == "Veg Zinger Burger") {
            price = 150.00 * quantity;
            return price;
        }
        else if (foodName == "Chicken Roll") {
            price = 140.00 * quantity;
            return price;
        }
        else if (foodName == "Veg Roll") {
            price = 110.00 * quantity;
            return price;
        }
        else if (foodName == "French Fries Regular") {
            price = 90.00 * quantity;
            return price;
        }
        else if (foodName == "French Fries Large") {
            price = 130.00 * quantity;
            return price;
        }
        else if (foodName == "Krushers Chocolate") {
            price = 140.00 * quantity;
            return price;
        }
        else if (foodName == "Krushers Oreo") {
            price = 150.00 * quantity;
            return price;
        }
        else if (foodName == "Pepsi") {
            price = 60.00 * quantity;
            return price;
        }
        else if (foodName == "7Up") {
            price = 60.00 * quantity;
            return price;
        }
        else if (foodName == "Chicken Strips 3 pcs") {
            price = 170.00 * quantity;
            return price;
        }
        else if (foodName == "Chicken Strips 5 pcs") {
            price = 260.00 * quantity;
            return price;
        }
        else if (foodName == "Rice Bowl Chicken") {
            price = 130.00 * quantity;
            return price;
        }
        else if (foodName == "Rice Bowl Veg") {
            price = 100.00 * quantity;
            return price;
        }
        else if (foodName == "Chocolate Lava Cake") {
            price = 110.00 * quantity;
            return price;
        }
        else if (foodName == "Brownie") {
            price = 90.00 * quantity;
            return price;
        }
        else if (foodName == "Chicken Meal Combo") {
            price = 320.00 * quantity;
            return price;
        }
        else if (foodName == "Family Feast") {
            price = 950.00 * quantity;
            return price;
        }
        else if (foodName == "Mini Bucket") {
            price = 280.00 * quantity;
            return price;
        }
        else {
            System.out.println("Food not found!");
        }

        return price;
    }
}