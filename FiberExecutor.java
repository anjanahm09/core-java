class FiberExecutor {

    public static void main(String[] args) {

        Fiber fiberOne = new Fiber();

        fiberOne.brand = "OpticNet";
        fiberOne.type = "Optical Fiber";
        fiberOne.price = 1500;
        fiberOne.length = 100;
        fiberOne.available = true;

        String[] usesOne = {"Internet Connection", "Telecommunication", "Cable TV"};
        fiberOne.uses = usesOne;

        String[] colorsOne = {"Yellow", "Orange"};
        fiberOne.colors = colorsOne;

        String[] sellersOne = {"Amazon", "Flipkart", "Reliance Digital"};
        fiberOne.sellers = sellersOne;


        Fiber fiberTwo = new Fiber();

        fiberTwo.brand = "FiberLink";
        fiberTwo.type = "Plastic Fiber";
        fiberTwo.price = 900;
        fiberTwo.length = 80;
        fiberTwo.available = true;

        String[] usesTwo = {"Networking", "Signal Transmission"};
        fiberTwo.uses = usesTwo;

        String[] colorsTwo = {"White", "Blue"};
        fiberTwo.colors = colorsTwo;

        String[] sellersTwo = {"Amazon", "Local Electronics Store"};
        fiberTwo.sellers = sellersTwo;


        Fiber fiberThree = new Fiber();

        fiberThree.brand = "NetConnect";
        fiberThree.type = "Glass Fiber";
        fiberThree.price = 2000;
        fiberThree.length = 120;
        fiberThree.available = true;

        String[] usesThree = {"High Speed Internet", "Telecommunication"};
        fiberThree.uses = usesThree;

        String[] colorsThree = {"Black", "Grey"};
        fiberThree.colors = colorsThree;

        String[] sellersThree = {"Flipkart", "Croma", "Reliance Digital"};
        fiberThree.sellers = sellersThree;


        Fiber fiberFour = new Fiber();

        fiberFour.brand = "SpeedFiber";
        fiberFour.type = "Optical Fiber";
        fiberFour.price = 1800;
        fiberFour.length = 110;
        fiberFour.available = true;

        String[] usesFour = {"Broadband Internet", "Cable Network"};
        fiberFour.uses = usesFour;

        String[] colorsFour = {"Yellow", "Green"};
        fiberFour.colors = colorsFour;

        String[] sellersFour = {"Amazon", "Flipkart", "Croma"};
        fiberFour.sellers = sellersFour;



        System.out.println("The brand of the fiber is " + fiberOne.brand);
        System.out.println("The type of the fiber is " + fiberOne.type);
        System.out.println("The price of the fiber is " + fiberOne.price);

        for(String use : fiberOne.uses){
            System.out.println(use);
        }

        for(String color : fiberOne.colors){
            System.out.println(color);
        }

        for(String seller : fiberOne.sellers){
            System.out.println(seller);
        }


        System.out.println("The brand of the fiber is " + fiberTwo.brand);
        System.out.println("The type of the fiber is " + fiberTwo.type);
        System.out.println("The price of the fiber is " + fiberTwo.price);

        for(String use : fiberTwo.uses){
            System.out.println(use);
        }

        for(String color : fiberTwo.colors){
            System.out.println(color);
        }

        for(String seller : fiberTwo.sellers){
            System.out.println(seller);
        }


        System.out.println("The brand of the fiber is " + fiberThree.brand);
        System.out.println("The type of the fiber is " + fiberThree.type);
        System.out.println("The price of the fiber is " + fiberThree.price);

        for(String use : fiberThree.uses){
            System.out.println(use);
        }

        for(String color : fiberThree.colors){
            System.out.println(color);
        }

        for(String seller : fiberThree.sellers){
            System.out.println(seller);
        }


        System.out.println("The brand of the fiber is " + fiberFour.brand);
        System.out.println("The type of the fiber is " + fiberFour.type);
        System.out.println("The price of the fiber is " + fiberFour.price);

        for(String use : fiberFour.uses){
            System.out.println(use);
        }

        for(String color : fiberFour.colors){
            System.out.println(color);
        }

        for(String seller : fiberFour.sellers){
            System.out.println(seller);
        }

    }
}