class Swiggy {

    public static double search(String foodName) {

        double price = 0.0;

        if (foodName == "Chicken Burger") {
            price = 120.00;
            return price;
        }
        else if (foodName == "Veg Burger") {
            price = 90.00;
            return price;
        }
        else if (foodName == "French Fries") {
            price = 85.00;
            return price;
        }
        else if (foodName == "Chicken Pizza") {
            price = 249.00;
            return price;
        }
        else if (foodName == "Veg Pizza") {
            price = 199.00;
            return price;
        }
        else if (foodName == "Chicken Biryani") {
            price = 180.00;
            return price;
        }
        else if (foodName == "Mutton Biryani") {
            price = 260.00;
            return price;
        }
        else if (foodName == "Paneer Tikka") {
            price = 170.00;
            return price;
        }
        else if (foodName == "Tandoori Chicken") {
            price = 240.00;
            return price;
        }
        else if (foodName == "Gobi Manchurian") {
            price = 150.00;
            return price;
        }
        else if (foodName == "Chole Bhature") {
            price = 140.00;
            return price;
        }
        else if (foodName == "Pav Bhaji") {
            price = 95.00;
            return price;
        }
        else if (foodName == "Masala Dosa") {
            price = 75.00;
            return price;
        }
        else if (foodName == "Idli Sambar") {
            price = 60.00;
            return price;
        }
        else if (foodName == "Spring Rolls") {
            price = 130.00;
            return price;
        }
        else if (foodName == "Chocolate Shake") {
            price = 110.00;
            return price;
        }
        else if (foodName == "Cold Coffee") {
            price = 95.00;
            return price;
        }
        else if (foodName == "Ice Cream") {
            price = 80.00;
            return price;
        }
        else if (foodName == "Brownie") {
            price = 120.00;
            return price;
        }
        else if (foodName == "Chicken Sandwich") {
            price = 105.00;
            return price;
        }
        else if (foodName == "Veg Sandwich") {
            price = 70.00;
            return price;
        }
        else if (foodName == "Fish Fry") {
            price = 210.00;
            return price;
        }
        else if (foodName == "Fried Chicken") {
            price = 230.00;
            return price;
        }
        else if (foodName == "Garlic Bread") {
            price = 85.00;
            return price;
        }
        else if (foodName == "Cheese Pasta") {
            price = 175.00;
            return price;
        }
        else {
            System.out.println("Food not found!");
        }

        return price;
    }

    public static double search(String foodName, int quantity) {

        double price = 0.0;

        if (foodName == "Chicken Burger") {
            price = 120.00 * quantity;
            return price;
        }
        else if (foodName == "Veg Burger") {
            price = 90.00 * quantity;
            return price;
        }
        else if (foodName == "French Fries") {
            price = 85.00 * quantity;
            return price;
        }
        else if (foodName == "Chicken Pizza") {
            price = 249.00 * quantity;
            return price;
        }
        else if (foodName == "Veg Pizza") {
            price = 199.00 * quantity;
            return price;
        }
        else if (foodName == "Chicken Biryani") {
            price = 180.00 * quantity;
            return price;
        }
        else if (foodName == "Mutton Biryani") {
            price = 260.00 * quantity;
            return price;
        }
        else if (foodName == "Paneer Tikka") {
            price = 170.00 * quantity;
            return price;
        }
        else if (foodName == "Tandoori Chicken") {
            price = 240.00 * quantity;
            return price;
        }
        else if (foodName == "Gobi Manchurian") {
            price = 150.00 * quantity;
            return price;
        }
        else if (foodName == "Chole Bhature") {
            price = 140.00 * quantity;
            return price;
        }
        else if (foodName == "Pav Bhaji") {
            price = 95.00 * quantity;
            return price;
        }
        else if (foodName == "Masala Dosa") {
            price = 75.00 * quantity;
            return price;
        }
        else if (foodName == "Idli Sambar") {
            price = 60.00 * quantity;
            return price;
        }
        else if (foodName == "Spring Rolls") {
            price = 130.00 * quantity;
            return price;
        }
        else if (foodName == "Chocolate Shake") {
            price = 110.00 * quantity;
            return price;
        }
        else if (foodName == "Cold Coffee") {
            price = 95.00 * quantity;
            return price;
        }
        else if (foodName == "Ice Cream") {
            price = 80.00 * quantity;
            return price;
        }
        else if (foodName == "Brownie") {
            price = 120.00 * quantity;
            return price;
        }
        else if (foodName == "Chicken Sandwich") {
            price = 105.00 * quantity;
            return price;
        }
        else if (foodName == "Veg Sandwich") {
            price = 70.00 * quantity;
            return price;
        }
        else if (foodName == "Fish Fry") {
            price = 210.00 * quantity;
            return price;
        }
        else if (foodName == "Fried Chicken") {
            price = 230.00 * quantity;
            return price;
        }
        else if (foodName == "Garlic Bread") {
            price = 85.00 * quantity;
            return price;
        }
        else if (foodName == "Cheese Pasta") {
            price = 175.00 * quantity;
            return price;
        }
        else {
            System.out.println("Food not found!");
        }

        return price;
    }
}