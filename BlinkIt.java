class BlinkIt {

    public static double search(String foodName) {

        double price = 0.0;

        if (foodName == "Nandini Butter") {
            price = 55.00;
            return price;
        }
        else if (foodName == "Yippee Noodles") {
            price = 28.00;
            return price;
        }
        else if (foodName == "Good Day Biscuits") {
            price = 45.00;
            return price;
        }
        else if (foodName == "Aashirvaad Atta 1kg") {
            price = 65.00;
            return price;
        }
        else if (foodName == "Tata Salt 1kg") {
            price = 25.00;
            return price;
        }
        else if (foodName == "Bru Instant Coffee") {
            price = 210.00;
            return price;
        }
        else if (foodName == "Red Label Tea") {
            price = 140.00;
            return price;
        }
        else if (foodName == "Nandini Milk 1L") {
            price = 48.00;
            return price;
        }
        else if (foodName == "Amul Paneer") {
            price = 95.00;
            return price;
        }
        else if (foodName == "Fresh Eggs Pack") {
            price = 72.00;
            return price;
        }
        else if (foodName == "Banana Dozen") {
            price = 60.00;
            return price;
        }
        else if (foodName == "Apple 1kg") {
            price = 180.00;
            return price;
        }
        else if (foodName == "Tomato 1kg") {
            price = 40.00;
            return price;
        }
        else if (foodName == "Potato 1kg") {
            price = 35.00;
            return price;
        }
        else if (foodName == "Onion 1kg") {
            price = 45.00;
            return price;
        }
        else if (foodName == "Sunflower Oil 1L") {
            price = 155.00;
            return price;
        }
        else if (foodName == "Fortune Rice 5kg") {
            price = 320.00;
            return price;
        }
        else if (foodName == "Maggi Pasta Pack") {
            price = 35.00;
            return price;
        }
        else if (foodName == "Lays Magic Masala") {
            price = 20.00;
            return price;
        }
        else if (foodName == "Dairy Milk Silk") {
            price = 95.00;
            return price;
        }
        else if (foodName == "Paper Boat Aamras") {
            price = 50.00;
            return price;
        }
        else if (foodName == "Thums Up 1L") {
            price = 75.00;
            return price;
        }
        else if (foodName == "Sprite 750ml") {
            price = 60.00;
            return price;
        }
        else if (foodName == "Greek Yogurt Cup") {
            price = 70.00;
            return price;
        }
        else if (foodName == "Peanut Butter 500g") {
            price = 220.00;
            return price;
        }
        else {
            System.out.println("Food not found!");
        }

        return price;
    }

    public static double search(String foodName, int quantity) {

        double price = 0.0;

        if (foodName == "Nandini Butter") {
            price = 55.00 * quantity;
            return price;
        }
        else if (foodName == "Yippee Noodles") {
            price = 28.00 * quantity;
            return price;
        }
        else if (foodName == "Good Day Biscuits") {
            price = 45.00 * quantity;
            return price;
        }
        else if (foodName == "Aashirvaad Atta 1kg") {
            price = 65.00 * quantity;
            return price;
        }
        else if (foodName == "Tata Salt 1kg") {
            price = 25.00 * quantity;
            return price;
        }
        else if (foodName == "Bru Instant Coffee") {
            price = 210.00 * quantity;
            return price;
        }
        else if (foodName == "Red Label Tea") {
            price = 140.00 * quantity;
            return price;
        }
        else if (foodName == "Nandini Milk 1L") {
            price = 48.00 * quantity;
            return price;
        }
        else if (foodName == "Amul Paneer") {
            price = 95.00 * quantity;
            return price;
        }
        else if (foodName == "Fresh Eggs Pack") {
            price = 72.00 * quantity;
            return price;
        }
        else if (foodName == "Banana Dozen") {
            price = 60.00 * quantity;
            return price;
        }
        else if (foodName == "Apple 1kg") {
            price = 180.00 * quantity;
            return price;
        }
        else if (foodName == "Tomato 1kg") {
            price = 40.00 * quantity;
            return price;
        }
        else if (foodName == "Potato 1kg") {
            price = 35.00 * quantity;
            return price;
        }
        else if (foodName == "Onion 1kg") {
            price = 45.00 * quantity;
            return price;
        }
        else if (foodName == "Sunflower Oil 1L") {
            price = 155.00 * quantity;
            return price;
        }
        else if (foodName == "Fortune Rice 5kg") {
            price = 320.00 * quantity;
            return price;
        }
        else if (foodName == "Maggi Pasta Pack") {
            price = 35.00 * quantity;
            return price;
        }
        else if (foodName == "Lays Magic Masala") {
            price = 20.00 * quantity;
            return price;
        }
        else if (foodName == "Dairy Milk Silk") {
            price = 95.00 * quantity;
            return price;
        }
        else if (foodName == "Paper Boat Aamras") {
            price = 50.00 * quantity;
            return price;
        }
        else if (foodName == "Thums Up 1L") {
            price = 75.00 * quantity;
            return price;
        }
        else if (foodName == "Sprite 750ml") {
            price = 60.00 * quantity;
            return price;
        }
        else if (foodName == "Greek Yogurt Cup") {
            price = 70.00 * quantity;
            return price;
        }
        else if (foodName == "Peanut Butter 500g") {
            price = 220.00 * quantity;
            return price;
        }
        else {
            System.out.println("Food not found!");
        }

        return price;
    }
}