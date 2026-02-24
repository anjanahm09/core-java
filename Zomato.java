class Zomato {

    public static double search(String foodName) {

        double price = 0.0;

        if (foodName == "Hyderabadi Biryani") {
            price = 210.00;
            return price;
        }
        else if (foodName == "Paneer Biryani") {
            price = 170.00;
            return price;
        }
        else if (foodName == "Veg Fried Rice") {
            price = 130.00;
            return price;
        }
        else if (foodName == "Chicken Fried Rice") {
            price = 165.00;
            return price;
        }
        else if (foodName == "Margherita Pizza") {
            price = 220.00;
            return price;
        }
        else if (foodName == "Farmhouse Pizza") {
            price = 310.00;
            return price;
        }
        else if (foodName == "Veg Burger") {
            price = 95.00;
            return price;
        }
        else if (foodName == "Chicken Burger") {
            price = 135.00;
            return price;
        }
        else if (foodName == "French Fries") {
            price = 90.00;
            return price;
        }
        else if (foodName == "White Sauce Pasta") {
            price = 185.00;
            return price;
        }
        else if (foodName == "Red Sauce Pasta") {
            price = 175.00;
            return price;
        }
        else if (foodName == "Tandoori Roti") {
            price = 25.00;
            return price;
        }
        else if (foodName == "Butter Chicken") {
            price = 260.00;
            return price;
        }
        else if (foodName == "Paneer Butter Masala") {
            price = 195.00;
            return price;
        }
        else if (foodName == "Masala Dosa") {
            price = 80.00;
            return price;
        }
        else if (foodName == "Idli Vada") {
            price = 65.00;
            return price;
        }
        else if (foodName == "Chole Bhature") {
            price = 150.00;
            return price;
        }
        else if (foodName == "Pav Bhaji") {
            price = 110.00;
            return price;
        }
        else if (foodName == "Gulab Jamun") {
            price = 70.00;
            return price;
        }
        else if (foodName == "Chocolate Brownie") {
            price = 130.00;
            return price;
        }
        else if (foodName == "Ice Cream Sundae") {
            price = 120.00;
            return price;
        }
        else if (foodName == "Cold Coffee") {
            price = 105.00;
            return price;
        }
        else if (foodName == "Lemon Soda") {
            price = 55.00;
            return price;
        }
        else if (foodName == "Chicken Tikka") {
            price = 240.00;
            return price;
        }
        else if (foodName == "Fish Curry") {
            price = 230.00;
            return price;
        }
        else {
            System.out.println("Food not found!");
        }

        return price;
    }

    public static double search(String foodName, int quantity) {

        double price = 0.0;

        if (foodName == "Hyderabadi Biryani") {
            price = 210.00 * quantity;
            return price;
        }
        else if (foodName == "Paneer Biryani") {
            price = 170.00 * quantity;
            return price;
        }
        else if (foodName == "Veg Fried Rice") {
            price = 130.00 * quantity;
            return price;
        }
        else if (foodName == "Chicken Fried Rice") {
            price = 165.00 * quantity;
            return price;
        }
        else if (foodName == "Margherita Pizza") {
            price = 220.00 * quantity;
            return price;
        }
        else if (foodName == "Farmhouse Pizza") {
            price = 310.00 * quantity;
            return price;
        }
        else if (foodName == "Veg Burger") {
            price = 95.00 * quantity;
            return price;
        }
        else if (foodName == "Chicken Burger") {
            price = 135.00 * quantity;
            return price;
        }
        else if (foodName == "French Fries") {
            price = 90.00 * quantity;
            return price;
        }
        else if (foodName == "White Sauce Pasta") {
            price = 185.00 * quantity;
            return price;
        }
        else if (foodName == "Red Sauce Pasta") {
            price = 175.00 * quantity;
            return price;
        }
        else if (foodName == "Tandoori Roti") {
            price = 25.00 * quantity;
            return price;
        }
        else if (foodName == "Butter Chicken") {
            price = 260.00 * quantity;
            return price;
        }
        else if (foodName == "Paneer Butter Masala") {
            price = 195.00 * quantity;
            return price;
        }
        else if (foodName == "Masala Dosa") {
            price = 80.00 * quantity;
            return price;
        }
        else if (foodName == "Idli Vada") {
            price = 65.00 * quantity;
            return price;
        }
        else if (foodName == "Chole Bhature") {
            price = 150.00 * quantity;
            return price;
        }
        else if (foodName == "Pav Bhaji") {
            price = 110.00 * quantity;
            return price;
        }
        else if (foodName == "Gulab Jamun") {
            price = 70.00 * quantity;
            return price;
        }
        else if (foodName == "Chocolate Brownie") {
            price = 130.00 * quantity;
            return price;
        }
        else if (foodName == "Ice Cream Sundae") {
            price = 120.00 * quantity;
            return price;
        }
        else if (foodName == "Cold Coffee") {
            price = 105.00 * quantity;
            return price;
        }
        else if (foodName == "Lemon Soda") {
            price = 55.00 * quantity;
            return price;
        }
        else if (foodName == "Chicken Tikka") {
            price = 240.00 * quantity;
            return price;
        }
        else if (foodName == "Fish Curry") {
            price = 230.00 * quantity;
            return price;
        }
        else {
            System.out.println("Food not found!");
        }

        return price;
    }
}