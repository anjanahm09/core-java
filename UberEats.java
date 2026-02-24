class UberEats {

    public static double search(String foodName) {

        double price = 0.0;

        if (foodName == "BBQ Chicken Pizza") {
            price = 275.00;
            return price;
        }
        else if (foodName == "Veg Supreme Pizza") {
            price = 240.00;
            return price;
        }
        else if (foodName == "Chicken Shawarma") {
            price = 160.00;
            return price;
        }
        else if (foodName == "Falafel Wrap") {
            price = 130.00;
            return price;
        }
        else if (foodName == "Grilled Chicken") {
            price = 250.00;
            return price;
        }
        else if (foodName == "Veg Noodles") {
            price = 120.00;
            return price;
        }
        else if (foodName == "Chicken Noodles") {
            price = 155.00;
            return price;
        }
        else if (foodName == "Paneer Roll") {
            price = 110.00;
            return price;
        }
        else if (foodName == "Chicken Roll") {
            price = 140.00;
            return price;
        }
        else if (foodName == "Cheese Burger") {
            price = 125.00;
            return price;
        }
        else if (foodName == "Double Chicken Burger") {
            price = 190.00;
            return price;
        }
        else if (foodName == "Hot Wings") {
            price = 210.00;
            return price;
        }
        else if (foodName == "Chicken Popcorn") {
            price = 170.00;
            return price;
        }
        else if (foodName == "Veg Momos") {
            price = 95.00;
            return price;
        }
        else if (foodName == "Chicken Momos") {
            price = 125.00;
            return price;
        }
        else if (foodName == "Chocolate Lava Cake") {
            price = 115.00;
            return price;
        }
        else if (foodName == "Strawberry Shake") {
            price = 100.00;
            return price;
        }
        else if (foodName == "Oreo Shake") {
            price = 120.00;
            return price;
        }
        else if (foodName == "Garlic Naan") {
            price = 35.00;
            return price;
        }
        else if (foodName == "Kadai Paneer") {
            price = 200.00;
            return price;
        }
        else if (foodName == "Chicken Curry") {
            price = 230.00;
            return price;
        }
        else if (foodName == "Veg Thali") {
            price = 180.00;
            return price;
        }
        else if (foodName == "Chicken Thali") {
            price = 240.00;
            return price;
        }
        else if (foodName == "Samosa Plate") {
            price = 60.00;
            return price;
        }
        else if (foodName == "French Toast") {
            price = 85.00;
            return price;
        }
        else {
            System.out.println("Food not found!");
        }

        return price;
    }

    public static double search(String foodName, int quantity) {

        double price = 0.0;

        if (foodName == "BBQ Chicken Pizza") {
            price = 275.00 * quantity;
            return price;
        }
        else if (foodName == "Veg Supreme Pizza") {
            price = 240.00 * quantity;
            return price;
        }
        else if (foodName == "Chicken Shawarma") {
            price = 160.00 * quantity;
            return price;
        }
        else if (foodName == "Falafel Wrap") {
            price = 130.00 * quantity;
            return price;
        }
        else if (foodName == "Grilled Chicken") {
            price = 250.00 * quantity;
            return price;
        }
        else if (foodName == "Veg Noodles") {
            price = 120.00 * quantity;
            return price;
        }
        else if (foodName == "Chicken Noodles") {
            price = 155.00 * quantity;
            return price;
        }
        else if (foodName == "Paneer Roll") {
            price = 110.00 * quantity;
            return price;
        }
        else if (foodName == "Chicken Roll") {
            price = 140.00 * quantity;
            return price;
        }
        else if (foodName == "Cheese Burger") {
            price = 125.00 * quantity;
            return price;
        }
        else if (foodName == "Double Chicken Burger") {
            price = 190.00 * quantity;
            return price;
        }
        else if (foodName == "Hot Wings") {
            price = 210.00 * quantity;
            return price;
        }
        else if (foodName == "Chicken Popcorn") {
            price = 170.00 * quantity;
            return price;
        }
        else if (foodName == "Veg Momos") {
            price = 95.00 * quantity;
            return price;
        }
        else if (foodName == "Chicken Momos") {
            price = 125.00 * quantity;
            return price;
        }
        else if (foodName == "Chocolate Lava Cake") {
            price = 115.00 * quantity;
            return price;
        }
        else if (foodName == "Strawberry Shake") {
            price = 100.00 * quantity;
            return price;
        }
        else if (foodName == "Oreo Shake") {
            price = 120.00 * quantity;
            return price;
        }
        else if (foodName == "Garlic Naan") {
            price = 35.00 * quantity;
            return price;
        }
        else if (foodName == "Kadai Paneer") {
            price = 200.00 * quantity;
            return price;
        }
        else if (foodName == "Chicken Curry") {
            price = 230.00 * quantity;
            return price;
        }
        else if (foodName == "Veg Thali") {
            price = 180.00 * quantity;
            return price;
        }
        else if (foodName == "Chicken Thali") {
            price = 240.00 * quantity;
            return price;
        }
        else if (foodName == "Samosa Plate") {
            price = 60.00 * quantity;
            return price;
        }
        else if (foodName == "French Toast") {
            price = 85.00 * quantity;
            return price;
        }
        else {
            System.out.println("Food not found!");
        }

        return price;
    }
}