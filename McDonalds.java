class McDonalds {

    public static double search(String foodName) {

        double price = 0.0;

        if (foodName == "McAloo Tikki Burger") {
            price = 60.00;
            return price;
        }
        else if (foodName == "McVeggie Burger") {
            price = 120.00;
            return price;
        }
        else if (foodName == "McChicken Burger") {
            price = 130.00;
            return price;
        }
        else if (foodName == "Filet-O-Fish") {
            price = 150.00;
            return price;
        }
        else if (foodName == "Maharaja Mac Veg") {
            price = 210.00;
            return price;
        }
        else if (foodName == "Maharaja Mac Chicken") {
            price = 230.00;
            return price;
        }
        else if (foodName == "Veg Pizza McPuff") {
            price = 45.00;
            return price;
        }
        else if (foodName == "Chicken Nuggets 6 pcs") {
            price = 160.00;
            return price;
        }
        else if (foodName == "Chicken Nuggets 9 pcs") {
            price = 210.00;
            return price;
        }
        else if (foodName == "French Fries Regular") {
            price = 80.00;
            return price;
        }
        else if (foodName == "French Fries Medium") {
            price = 100.00;
            return price;
        }
        else if (foodName == "French Fries Large") {
            price = 120.00;
            return price;
        }
        else if (foodName == "Coke") {
            price = 70.00;
            return price;
        }
        else if (foodName == "Sprite") {
            price = 70.00;
            return price;
        }
        else if (foodName == "Fanta") {
            price = 70.00;
            return price;
        }
        else if (foodName == "Cold Coffee") {
            price = 110.00;
            return price;
        }
        else if (foodName == "Chocolate Shake") {
            price = 120.00;
            return price;
        }
        else if (foodName == "Strawberry Shake") {
            price = 120.00;
            return price;
        }
        else if (foodName == "Soft Serve Cone") {
            price = 35.00;
            return price;
        }
        else if (foodName == "McFlurry Oreo") {
            price = 90.00;
            return price;
        }
        else if (foodName == "McFlurry Chocolate") {
            price = 95.00;
            return price;
        }
        else if (foodName == "Veg Wrap") {
            price = 110.00;
            return price;
        }
        else if (foodName == "Chicken Wrap") {
            price = 130.00;
            return price;
        }
        else if (foodName == "Breakfast Hash Brown") {
            price = 50.00;
            return price;
        }
        else if (foodName == "McEgg Burger") {
            price = 55.00;
            return price;
        }
        else {
            System.out.println("Food not found!");
        }

        return price;
    }


    public static double search(String foodName, int quantity) {

        double price = 0.0;

        if (foodName == "McAloo Tikki Burger") {
            price = 60.00 * quantity;
            return price;
        }
        else if (foodName == "McVeggie Burger") {
            price = 120.00 * quantity;
            return price;
        }
        else if (foodName == "McChicken Burger") {
            price = 130.00 * quantity;
            return price;
        }
        else if (foodName == "Filet-O-Fish") {
            price = 150.00 * quantity;
            return price;
        }
        else if (foodName == "Maharaja Mac Veg") {
            price = 210.00 * quantity;
            return price;
        }
        else if (foodName == "Maharaja Mac Chicken") {
            price = 230.00 * quantity;
            return price;
        }
        else if (foodName == "Veg Pizza McPuff") {
            price = 45.00 * quantity;
            return price;
        }
        else if (foodName == "Chicken Nuggets 6 pcs") {
            price = 160.00 * quantity;
            return price;
        }
        else if (foodName == "Chicken Nuggets 9 pcs") {
            price = 210.00 * quantity;
            return price;
        }
        else if (foodName == "French Fries Regular") {
            price = 80.00 * quantity;
            return price;
        }
        else if (foodName == "French Fries Medium") {
            price = 100.00 * quantity;
            return price;
        }
        else if (foodName == "French Fries Large") {
            price = 120.00 * quantity;
            return price;
        }
        else if (foodName == "Coke") {
            price = 70.00 * quantity;
            return price;
        }
        else if (foodName == "Sprite") {
            price = 70.00 * quantity;
            return price;
        }
        else if (foodName == "Fanta") {
            price = 70.00 * quantity;
            return price;
        }
        else if (foodName == "Cold Coffee") {
            price = 110.00 * quantity;
            return price;
        }
        else if (foodName == "Chocolate Shake") {
            price = 120.00 * quantity;
            return price;
        }
        else if (foodName == "Strawberry Shake") {
            price = 120.00 * quantity;
            return price;
        }
        else if (foodName == "Soft Serve Cone") {
            price = 35.00 * quantity;
            return price;
        }
        else if (foodName == "McFlurry Oreo") {
            price = 90.00 * quantity;
            return price;
        }
        else if (foodName == "McFlurry Chocolate") {
            price = 95.00 * quantity;
            return price;
        }
        else if (foodName == "Veg Wrap") {
            price = 110.00 * quantity;
            return price;
        }
        else if (foodName == "Chicken Wrap") {
            price = 130.00 * quantity;
            return price;
        }
        else if (foodName == "Breakfast Hash Brown") {
            price = 50.00 * quantity;
            return price;
        }
        else if (foodName == "McEgg Burger") {
            price = 55.00 * quantity;
            return price;
        }
        else {
            System.out.println("Food not found!");
        }

        return price;
    }
}