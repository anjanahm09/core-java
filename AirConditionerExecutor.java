class AirConditionerExecutor {

    public static void main(String[] args) {

        AirConditioner acOne = new AirConditioner();

        acOne.brand = "LG";
        acOne.capacity = 1;
        acOne.price = 35000;
        acOne.type = "Split";
        acOne.working = true;

        String[] modesOne = {"Cool", "Fan", "Dry"};
        acOne.modes = modesOne;

        String[] featuresOne = {"Inverter Technology", "Energy Saving", "Low Noise"};
        acOne.features = featuresOne;

        String[] sellersOne = {"Amazon", "Flipkart", "Reliance Digital"};
        acOne.sellers = sellersOne;


        AirConditioner acTwo = new AirConditioner();

        acTwo.brand = "Samsung";
        acTwo.capacity = 1;
        acTwo.price = 37000;
        acTwo.type = "Split";
        acTwo.working = true;

        String[] modesTwo = {"Cool", "Fan", "Turbo"};
        acTwo.modes = modesTwo;

        String[] featuresTwo = {"Digital Inverter", "Fast Cooling", "Sleep Mode"};
        acTwo.features = featuresTwo;

        String[] sellersTwo = {"Amazon", "Croma", "Reliance Digital"};
        acTwo.sellers = sellersTwo;


        AirConditioner acThree = new AirConditioner();

        acThree.brand = "Voltas";
        acThree.capacity = 2;
        acThree.price = 42000;
        acThree.type = "Window";
        acThree.working = true;

        String[] modesThree = {"Cool", "Fan", "Dry"};
        acThree.modes = modesThree;

        String[] featuresThree = {"Turbo Cooling", "Low Power Consumption", "Auto Restart"};
        acThree.features = featuresThree;

        String[] sellersThree = {"Flipkart", "Amazon", "Croma"};
        acThree.sellers = sellersThree;


        AirConditioner acFour = new AirConditioner();

        acFour.brand = "Daikin";
        acFour.capacity = 1;
        acFour.price = 45000;
        acFour.type = "Split";
        acFour.working = true;

        String[] modesFour = {"Cool", "Fan", "Sleep"};
        acFour.modes = modesFour;

        String[] featuresFour = {"Inverter Technology", "Silent Operation", "Energy Efficient"};
        acFour.features = featuresFour;

        String[] sellersFour = {"Amazon", "Flipkart", "Reliance Digital", "Croma"};
        acFour.sellers = sellersFour;



        System.out.println("The brand of the AC is " + acOne.brand);
        System.out.println("The capacity of the AC is " + acOne.capacity + " Ton");
        System.out.println("The price of the AC is " + acOne.price);

        for(String mode : acOne.modes){
            System.out.println(mode);
        }

        for(String feature : acOne.features){
            System.out.println(feature);
        }

        for(String seller : acOne.sellers){
            System.out.println(seller);
        }


        System.out.println("The brand of the AC is " + acTwo.brand);
        System.out.println("The capacity of the AC is " + acTwo.capacity + " Ton");
        System.out.println("The price of the AC is " + acTwo.price);

        for(String mode : acTwo.modes){
            System.out.println(mode);
        }

        for(String feature : acTwo.features){
            System.out.println(feature);
        }

        for(String seller : acTwo.sellers){
            System.out.println(seller);
        }


        System.out.println("The brand of the AC is " + acThree.brand);
        System.out.println("The capacity of the AC is " + acThree.capacity + " Ton");
        System.out.println("The price of the AC is " + acThree.price);

        for(String mode : acThree.modes){
            System.out.println(mode);
        }

        for(String feature : acThree.features){
            System.out.println(feature);
        }

        for(String seller : acThree.sellers){
            System.out.println(seller);
        }


        System.out.println("The brand of the AC is " + acFour.brand);
        System.out.println("The capacity of the AC is " + acFour.capacity + " Ton");
        System.out.println("The price of the AC is " + acFour.price);

        for(String mode : acFour.modes){
            System.out.println(mode);
        }

        for(String feature : acFour.features){
            System.out.println(feature);
        }

        for(String seller : acFour.sellers){
            System.out.println(seller);
        }

    }
}