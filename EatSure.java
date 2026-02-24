class EatSure {

    public static double search(String foodName) {

        double price = 0.0;

        if (foodName == "Veg Thali") {
            price = 180.00;
            return price;
        }
        else if (foodName == "Paneer Thali") {
            price = 220.00;
            return price;
        }
        else if (foodName == "Chicken Thali") {
            price = 260.00;
            return price;
        }
        else if (foodName == "Dal Khichdi") {
            price = 120.00;
            return price;
        }
        else if (foodName == "Jeera Rice") {
            price = 110.00;
            return price;
        }
        else if (foodName == "Veg Pulao") {
            price = 140.00;
            return price;
        }
        else if (foodName == "Chicken Pulao") {
            price = 190.00;
            return price;
        }
        else if (foodName == "Paneer Butter Masala") {
            price = 210.00;
            return price;
        }
        else if (foodName == "Butter Chicken") {
            price = 280.00;
            return price;
        }
        else if (foodName == "Chapati (2 pcs)") {
            price = 40.00;
            return price;
        }
        else if (foodName == "Tandoori Roti") {
            price = 25.00;
            return price;
        }
        else if (foodName == "Curd Rice") {
            price = 90.00;
            return price;
        }
        else if (foodName == "Lemon Rice") {
            price = 95.00;
            return price;
        }
        else if (foodName == "Masala Dosa") {
            price = 80.00;
            return price;
        }
        else if (foodName == "Idli (2 pcs)") {
            price = 50.00;
            return price;
        }
        else if (foodName == "Vada (2 pcs)") {
            price = 60.00;
            return price;
        }
        else if (foodName == "Upma") {
            price = 55.00;
            return price;
        }
        else if (foodName == "Poha") {
            price = 60.00;
            return price;
        }
        else if (foodName == "Gulab Jamun") {
            price = 70.00;
            return price;
        }
        else if (foodName == "Rasgulla") {
            price = 80.00;
            return price;
        }
        else if (foodName == "Ice Cream Cup") {
            price = 65.00;
            return price;
        }
        else if (foodName == "Lassi") {
            price = 75.00;
            return price;
        }
        else if (foodName == "Buttermilk") {
            price = 30.00;
            return price;
        }
        else if (foodName == "Mineral Water") {
            price = 20.00;
            return price;
        }
        else if (foodName == "Cold Coffee") {
            price = 110.00;
            return price;
        }
        else {
            System.out.println("Food not found!");
        }

        return price;
    }

    public static double search(String foodName, int quantity) {

        double price = 0.0;

        if (foodName == "Veg Thali") {
            price = 180.00 * quantity;
            return price;
        }
        else if (foodName == "Paneer Thali") {
            price = 220.00 * quantity;
            return price;
        }
        else if (foodName == "Chicken Thali") {
            price = 260.00 * quantity;
            return price;
        }
        else if (foodName == "Dal Khichdi") {
            price = 120.00 * quantity;
            return price;
        }
        else if (foodName == "Jeera Rice") {
            price = 110.00 * quantity;
            return price;
        }
        else if (foodName == "Veg Pulao") {
            price = 140.00 * quantity;
            return price;
        }
        else if (foodName == "Chicken Pulao") {
            price = 190.00 * quantity;
            return price;
        }
        else if (foodName == "Paneer Butter Masala") {
            price = 210.00 * quantity;
            return price;
        }
        else if (foodName == "Butter Chicken") {
            price = 280.00 * quantity;
            return price;
        }
        else if (foodName == "Chapati (2 pcs)") {
            price = 40.00 * quantity;
            return price;
        }
        else if (foodName == "Tandoori Roti") {
            price = 25.00 * quantity;
            return price;
        }
        else if (foodName == "Curd Rice") {
            price = 90.00 * quantity;
            return price;
        }
        else if (foodName == "Lemon Rice") {
            price = 95.00 * quantity;
            return price;
        }
        else if (foodName == "Masala Dosa") {
            price = 80.00 * quantity;
            return price;
        }
        else if (foodName == "Idli (2 pcs)") {
            price = 50.00 * quantity;
            return price;
        }
        else if (foodName == "Vada (2 pcs)") {
            price = 60.00 * quantity;
            return price;
        }
        else if (foodName == "Upma") {
            price = 55.00 * quantity;
            return price;
        }
        else if (foodName == "Poha") {
            price = 60.00 * quantity;
            return price;
        }
        else if (foodName == "Gulab Jamun") {
            price = 70.00 * quantity;
            return price;
        }
        else if (foodName == "Rasgulla") {
            price = 80.00 * quantity;
            return price;
        }
        else if (foodName == "Ice Cream Cup") {
            price = 65.00 * quantity;
            return price;
        }
        else if (foodName == "Lassi") {
            price = 75.00 * quantity;
            return price;
        }
        else if (foodName == "Buttermilk") {
            price = 30.00 * quantity;
            return price;
        }
        else if (foodName == "Mineral Water") {
            price = 20.00 * quantity;
            return price;
        }
        else if (foodName == "Cold Coffee") {
            price = 110.00 * quantity;
            return price;
        }
        else {
            System.out.println("Food not found!");
        }

        return price;
    }
}