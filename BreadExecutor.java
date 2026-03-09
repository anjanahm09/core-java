class BreadExecutor {

    public static void main(String[] args) {

        Bread breadOne = new Bread();

        breadOne.name = "White Bread";
        breadOne.brand = "Britannia";
        breadOne.price = 40;
        breadOne.weight = 400;
        breadOne.type = "Soft";
        breadOne.fresh = true;

        String[] ingredientsOne = {"Wheat Flour", "Yeast", "Sugar", "Salt"};
        breadOne.ingredients = ingredientsOne;

        String[] shopsOne = {"Reliance Smart", "DMart", "More Supermarket"};
        breadOne.availableShops = shopsOne;

        String[] flavorsOne = {"Plain", "Butter"};
        breadOne.flavors = flavorsOne;


        Bread breadTwo = new Bread();

        breadTwo.name = "Brown Bread";
        breadTwo.brand = "Harvest Gold";
        breadTwo.price = 45;
        breadTwo.weight = 400;
        breadTwo.type = "Healthy";
        breadTwo.fresh = true;

        String[] ingredientsTwo = {"Whole Wheat", "Yeast", "Salt"};
        breadTwo.ingredients = ingredientsTwo;

        String[] shopsTwo = {"Reliance Smart", "Local Bakery", "More Supermarket"};
        breadTwo.availableShops = shopsTwo;

        String[] flavorsTwo = {"Plain", "Honey"};
        breadTwo.flavors = flavorsTwo;


        Bread breadThree = new Bread();

        breadThree.name = "Milk Bread";
        breadThree.brand = "Modern";
        breadThree.price = 50;
        breadThree.weight = 450;
        breadThree.type = "Soft";
        breadThree.fresh = true;

        String[] ingredientsThree = {"Wheat Flour", "Milk", "Sugar", "Butter"};
        breadThree.ingredients = ingredientsThree;

        String[] shopsThree = {"DMart", "Reliance Smart", "Local Bakery"};
        breadThree.availableShops = shopsThree;

        String[] flavorsThree = {"Milk", "Butter"};
        breadThree.flavors = flavorsThree;


        Bread breadFour = new Bread();

        breadFour.name = "Multigrain Bread";
        breadFour.brand = "Britannia";
        breadFour.price = 60;
        breadFour.weight = 450;
        breadFour.type = "Healthy";
        breadFour.fresh = true;

        String[] ingredientsFour = {"Wheat", "Oats", "Barley", "Flax Seeds"};
        breadFour.ingredients = ingredientsFour;

        String[] shopsFour = {"Reliance Smart", "DMart", "Croma Supermarket"};
        breadFour.availableShops = shopsFour;

        String[] flavorsFour = {"Plain", "Grain"};
        breadFour.flavors = flavorsFour;



        System.out.println("The name of the bread is " + breadOne.name);
        System.out.println("The brand of the bread is " + breadOne.brand);
        System.out.println("The price of the bread is " + breadOne.price);

        for(String ingredient : breadOne.ingredients){
            System.out.println(ingredient);
        }

        for(String shop : breadOne.availableShops){
            System.out.println(shop);
        }

        for(String flavor : breadOne.flavors){
            System.out.println(flavor);
        }


        System.out.println("The name of the bread is " + breadTwo.name);
        System.out.println("The brand of the bread is " + breadTwo.brand);
        System.out.println("The price of the bread is " + breadTwo.price);

        for(String ingredient : breadTwo.ingredients){
            System.out.println(ingredient);
        }

        for(String shop : breadTwo.availableShops){
            System.out.println(shop);
        }

        for(String flavor : breadTwo.flavors){
            System.out.println(flavor);
        }


        System.out.println("The name of the bread is " + breadThree.name);
        System.out.println("The brand of the bread is " + breadThree.brand);
        System.out.println("The price of the bread is " + breadThree.price);

        for(String ingredient : breadThree.ingredients){
            System.out.println(ingredient);
        }

        for(String shop : breadThree.availableShops){
            System.out.println(shop);
        }

        for(String flavor : breadThree.flavors){
            System.out.println(flavor);
        }


        System.out.println("The name of the bread is " + breadFour.name);
        System.out.println("The brand of the bread is " + breadFour.brand);
        System.out.println("The price of the bread is " + breadFour.price);

        for(String ingredient : breadFour.ingredients){
            System.out.println(ingredient);
        }

        for(String shop : breadFour.availableShops){
            System.out.println(shop);
        }

        for(String flavor : breadFour.flavors){
            System.out.println(flavor);
        }

    }
}