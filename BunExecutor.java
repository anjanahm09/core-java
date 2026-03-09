class BunExecutor {

    public static void main(String[] args) {

        Bun classicBurger = new Bun();

        classicBurger.bunType = "Classic Burger Bun";
        classicBurger.companyName = "Britannia";
        classicBurger.cost = 42;
        classicBurger.mass = 210;
        classicBurger.taste = "Plain";
        classicBurger.structure = "Round";
        classicBurger.isFresh = true;
        classicBurger.packCount = 4;
        classicBurger.manufacturingDate = "05-March-2026";
        classicBurger.bestBeforeDate = "10-March-2026";

        String[] classicIngredients = {"Wheat Flour", "Yeast", "Salt", "Sugar", "Butter"};
        classicBurger.components = classicIngredients;

        String[] classicShops = {"Reliance Smart", "DMart", "Neighborhood Bakery", "More Supermarket"};
        classicBurger.shopNames = classicShops;


        Bun creamyMilkBun = new Bun();

        creamyMilkBun.bunType = "Creamy Milk Bun";
        creamyMilkBun.companyName = "Harvest Gold";
        creamyMilkBun.cost = 36;
        creamyMilkBun.mass = 185;
        creamyMilkBun.taste = "Milk Flavor";
        creamyMilkBun.structure = "Circular";
        creamyMilkBun.isFresh = true;
        creamyMilkBun.packCount = 6;
        creamyMilkBun.manufacturingDate = "06-March-2026";
        creamyMilkBun.bestBeforeDate = "11-March-2026";

        String[] milkIngredients = {"Refined Flour", "Milk Powder", "Yeast", "Sugar", "Salt"};
        creamyMilkBun.components = milkIngredients;

        String[] milkShops = {"Reliance Smart", "Nilgiris Store", "Local Bakery", "Spar Market"};
        creamyMilkBun.shopNames = milkShops;


        Bun honeySweetBun = new Bun();

        honeySweetBun.bunType = "Honey Sweet Bun";
        honeySweetBun.companyName = "Modern Foods";
        honeySweetBun.cost = 33;
        honeySweetBun.mass = 175;
        honeySweetBun.taste = "Sweet";
        honeySweetBun.structure = "Oval";
        honeySweetBun.isFresh = true;
        honeySweetBun.packCount = 5;
        honeySweetBun.manufacturingDate = "06-March-2026";
        honeySweetBun.bestBeforeDate = "12-March-2026";

        String[] sweetIngredients = {"Wheat Flour", "Sugar", "Yeast", "Butter", "Salt"};
        honeySweetBun.components = sweetIngredients;

        String[] sweetShops = {"More Supermarket", "Neighborhood Bakery", "DMart", "Reliance Smart"};
        honeySweetBun.shopNames = sweetShops;


        Bun coconutDelight = new Bun();

        coconutDelight.bunType = "Coconut Delight Bun";
        coconutDelight.companyName = "Bakery Fresh";
        coconutDelight.cost = 46;
        coconutDelight.mass = 195;
        coconutDelight.taste = "Coconut";
        coconutDelight.structure = "Round";
        coconutDelight.isFresh = true;
        coconutDelight.packCount = 4;
        coconutDelight.manufacturingDate = "07-March-2026";
        coconutDelight.bestBeforeDate = "12-March-2026";

        String[] coconutIngredients = {"Refined Flour", "Coconut", "Sugar", "Yeast", "Butter"};
        coconutDelight.components = coconutIngredients;

        String[] coconutShops = {"Local Bakery", "Reliance Smart", "More Supermarket", "DMart"};
        coconutDelight.shopNames = coconutShops;



        System.out.println("The bun type is " + classicBurger.bunType);
        System.out.println("The bun is produced by " + classicBurger.companyName);
        System.out.println("The price of the bun pack is " + classicBurger.cost);
        System.out.println("The ingredients used in this bun are:");
        for(String item : classicBurger.components){
            System.out.println(item);
        }
        System.out.println("This bun is available in the following shops:");
        for(String shop : classicBurger.shopNames){
            System.out.println(shop);
        }


        System.out.println("The bun type is " + creamyMilkBun.bunType);
        System.out.println("The bun is produced by " + creamyMilkBun.companyName);
        System.out.println("The price of the bun pack is " + creamyMilkBun.cost);
        System.out.println("The ingredients used in this bun are:");
        for(String item : creamyMilkBun.components){
            System.out.println(item);
        }
        System.out.println("This bun is available in the following shops:");
        for(String shop : creamyMilkBun.shopNames){
            System.out.println(shop);
        }


        System.out.println("The bun type is " + honeySweetBun.bunType);
        System.out.println("The bun is produced by " + honeySweetBun.companyName);
        System.out.println("The price of the bun pack is " + honeySweetBun.cost);
        System.out.println("The ingredients used in this bun are:");
        for(String item : honeySweetBun.components){
            System.out.println(item);
        }
        System.out.println("This bun is available in the following shops:");
        for(String shop : honeySweetBun.shopNames){
            System.out.println(shop);
        }


        System.out.println("The bun type is " + coconutDelight.bunType);
        System.out.println("The bun is produced by " + coconutDelight.companyName);
        System.out.println("The price of the bun pack is " + coconutDelight.cost);
        System.out.println("The ingredients used in this bun are:");
        for(String item : coconutDelight.components){
            System.out.println(item);
        }
        System.out.println("This bun is available in the following shops:");
        for(String shop : coconutDelight.shopNames){
            System.out.println(shop);
        }

    }
}