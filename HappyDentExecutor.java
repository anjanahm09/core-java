class HappyDentExecutor {

    public static void main(String[] args) {

        HappyDent mintChewingGum = new HappyDent();

        mintChewingGum.taste = "Mint";
        mintChewingGum.cost = 10;
        mintChewingGum.pieces = 6;
        mintChewingGum.company = "HappyDent";
        mintChewingGum.sugarless = true;
        mintChewingGum.netWeight = 20;

        String[] mintMaterials = {"Xylitol", "Gum Base", "Mint Flavor", "Sweeteners"};
        mintChewingGum.materials = mintMaterials;

        String[] mintStores = {"Reliance Smart", "More Supermarket", "Local Kirana Store", "Medical Shop"};
        mintChewingGum.storeNames = mintStores;


        HappyDent strawberryChewingGum = new HappyDent();

        strawberryChewingGum.taste = "Strawberry";
        strawberryChewingGum.cost = 12;
        strawberryChewingGum.pieces = 8;
        strawberryChewingGum.company = "HappyDent";
        strawberryChewingGum.sugarless = true;
        strawberryChewingGum.netWeight = 22;

        String[] strawberryMaterials = {"Xylitol", "Gum Base", "Strawberry Flavor", "Sweeteners"};
        strawberryChewingGum.materials = strawberryMaterials;

        String[] strawberryStores = {"Reliance Smart", "DMart", "Medical Shop", "Neighborhood Store"};
        strawberryChewingGum.storeNames = strawberryStores;


        HappyDent orangeChewingGum = new HappyDent();

        orangeChewingGum.taste = "Orange";
        orangeChewingGum.cost = 11;
        orangeChewingGum.pieces = 7;
        orangeChewingGum.company = "HappyDent";
        orangeChewingGum.sugarless = true;
        orangeChewingGum.netWeight = 21;

        String[] orangeMaterials = {"Xylitol", "Gum Base", "Orange Flavor", "Sweeteners"};
        orangeChewingGum.materials = orangeMaterials;

        String[] orangeStores = {"More Supermarket", "Spar Market", "Medical Shop", "Local Kirana Store"};
        orangeChewingGum.storeNames = orangeStores;


        HappyDent watermelonChewingGum = new HappyDent();

        watermelonChewingGum.taste = "Watermelon";
        watermelonChewingGum.cost = 13;
        watermelonChewingGum.pieces = 6;
        watermelonChewingGum.company = "HappyDent";
        watermelonChewingGum.sugarless = true;
        watermelonChewingGum.netWeight = 23;

        String[] watermelonMaterials = {"Xylitol", "Gum Base", "Watermelon Flavor", "Sweeteners"};
        watermelonChewingGum.materials = watermelonMaterials;

        String[] watermelonStores = {"Reliance Smart", "DMart", "Local Kirana Store", "Medical Shop"};
        watermelonChewingGum.storeNames = watermelonStores;



        System.out.println("The chewing gum brand is " + mintChewingGum.company);
        System.out.println("The flavor of the gum is " + mintChewingGum.taste);
        System.out.println("The price of the gum is " + mintChewingGum.cost);
        System.out.println("The ingredients used in this gum are:");
        for(String item : mintChewingGum.materials){
            System.out.println(item);
        }
        System.out.println("This gum is available in the following stores:");
        for(String store : mintChewingGum.storeNames){
            System.out.println(store);
        }


        System.out.println("The chewing gum brand is " + strawberryChewingGum.company);
        System.out.println("The flavor of the gum is " + strawberryChewingGum.taste);
        System.out.println("The price of the gum is " + strawberryChewingGum.cost);
        System.out.println("The ingredients used in this gum are:");
        for(String item : strawberryChewingGum.materials){
            System.out.println(item);
        }
        System.out.println("This gum is available in the following stores:");
        for(String store : strawberryChewingGum.storeNames){
            System.out.println(store);
        }


        System.out.println("The chewing gum brand is " + orangeChewingGum.company);
        System.out.println("The flavor of the gum is " + orangeChewingGum.taste);
        System.out.println("The price of the gum is " + orangeChewingGum.cost);
        System.out.println("The ingredients used in this gum are:");
        for(String item : orangeChewingGum.materials){
            System.out.println(item);
        }
        System.out.println("This gum is available in the following stores:");
        for(String store : orangeChewingGum.storeNames){
            System.out.println(store);
        }


        System.out.println("The chewing gum brand is " + watermelonChewingGum.company);
        System.out.println("The flavor of the gum is " + watermelonChewingGum.taste);
        System.out.println("The price of the gum is " + watermelonChewingGum.cost);
        System.out.println("The ingredients used in this gum are:");
        for(String item : watermelonChewingGum.materials){
            System.out.println(item);
        }
        System.out.println("This gum is available in the following stores:");
        for(String store : watermelonChewingGum.storeNames){
            System.out.println(store);
        }

    }
}