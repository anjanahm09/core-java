class Dominos {

    public static double search(String foodName) {

        double price = 0.0;

        if (foodName == "Margherita Pizza") {
            price = 199.00;
            return price;
        }
        else if (foodName == "Farmhouse Pizza") {
            price = 299.00;
            return price;
        }
        else if (foodName == "Peppy Paneer Pizza") {
            price = 289.00;
            return price;
        }
        else if (foodName == "Veg Extravaganza") {
            price = 349.00;
            return price;
        }
        else if (foodName == "Deluxe Veggie") {
            price = 259.00;
            return price;
        }
        else if (foodName == "Chicken Dominator") {
            price = 399.00;
            return price;
        }
        else if (foodName == "Pepper Barbecue Chicken") {
            price = 329.00;
            return price;
        }
        else if (foodName == "Chicken Sausage Pizza") {
            price = 279.00;
            return price;
        }
        else if (foodName == "Indi Chicken Tikka") {
            price = 369.00;
            return price;
        }
        else if (foodName == "Paneer Makhani Pizza") {
            price = 319.00;
            return price;
        }
        else if (foodName == "Garlic Breadsticks") {
            price = 129.00;
            return price;
        }
        else if (foodName == "Stuffed Garlic Bread") {
            price = 159.00;
            return price;
        }
        else if (foodName == "Cheese Burst Pizza") {
            price = 359.00;
            return price;
        }
        else if (foodName == "Taco Mexicana") {
            price = 309.00;
            return price;
        }
        else if (foodName == "Veg Parcel") {
            price = 49.00;
            return price;
        }
        else if (foodName == "Chicken Parcel") {
            price = 59.00;
            return price;
        }
        else if (foodName == "Choco Lava Cake") {
            price = 109.00;
            return price;
        }
        else if (foodName == "Butterscotch Mousse Cake") {
            price = 119.00;
            return price;
        }
        else if (foodName == "Coke") {
            price = 60.00;
            return price;
        }
        else if (foodName == "Pepsi") {
            price = 60.00;
            return price;
        }
        else if (foodName == "Sprite") {
            price = 60.00;
            return price;
        }
        else if (foodName == "Chicken Wings") {
            price = 199.00;
            return price;
        }
        else if (foodName == "Veg Pasta Italiano") {
            price = 139.00;
            return price;
        }
        else if (foodName == "Non Veg Pasta Italiano") {
            price = 159.00;
            return price;
        }
        else if (foodName == "Cheese Dip") {
            price = 35.00;
            return price;
        }
        else {
            System.out.println("Food not found!");
        }

        return price;
    }

    public static double search(String foodName, int quantity) {

        double price = 0.0;

        if (foodName == "Margherita Pizza") {
            price = 199.00 * quantity;
            return price;
        }
        else if (foodName == "Farmhouse Pizza") {
            price = 299.00 * quantity;
            return price;
        }
        else if (foodName == "Peppy Paneer Pizza") {
            price = 289.00 * quantity;
            return price;
        }
        else if (foodName == "Veg Extravaganza") {
            price = 349.00 * quantity;
            return price;
        }
        else if (foodName == "Deluxe Veggie") {
            price = 259.00 * quantity;
            return price;
        }
        else if (foodName == "Chicken Dominator") {
            price = 399.00 * quantity;
            return price;
        }
        else if (foodName == "Pepper Barbecue Chicken") {
            price = 329.00 * quantity;
            return price;
        }
        else if (foodName == "Chicken Sausage Pizza") {
            price = 279.00 * quantity;
            return price;
        }
        else if (foodName == "Indi Chicken Tikka") {
            price = 369.00 * quantity;
            return price;
        }
        else if (foodName == "Paneer Makhani Pizza") {
            price = 319.00 * quantity;
            return price;
        }
        else if (foodName == "Garlic Breadsticks") {
            price = 129.00 * quantity;
            return price;
        }
        else if (foodName == "Stuffed Garlic Bread") {
            price = 159.00 * quantity;
            return price;
        }
        else if (foodName == "Cheese Burst Pizza") {
            price = 359.00 * quantity;
            return price;
        }
        else if (foodName == "Taco Mexicana") {
            price = 309.00 * quantity;
            return price;
        }
        else if (foodName == "Veg Parcel") {
            price = 49.00 * quantity;
            return price;
        }
        else if (foodName == "Chicken Parcel") {
            price = 59.00 * quantity;
            return price;
        }
        else if (foodName == "Choco Lava Cake") {
            price = 109.00 * quantity;
            return price;
        }
        else if (foodName == "Butterscotch Mousse Cake") {
            price = 119.00 * quantity;
            return price;
        }
        else if (foodName == "Coke") {
            price = 60.00 * quantity;
            return price;
        }
        else if (foodName == "Pepsi") {
            price = 60.00 * quantity;
            return price;
        }
        else if (foodName == "Sprite") {
            price = 60.00 * quantity;
            return price;
        }
        else if (foodName == "Chicken Wings") {
            price = 199.00 * quantity;
            return price;
        }
        else if (foodName == "Veg Pasta Italiano") {
            price = 139.00 * quantity;
            return price;
        }
        else if (foodName == "Non Veg Pasta Italiano") {
            price = 159.00 * quantity;
            return price;
        }
        else if (foodName == "Cheese Dip") {
            price = 35.00 * quantity;
            return price;
        }
        else {
            System.out.println("Food not found!");
        }

        return price;
    }
}