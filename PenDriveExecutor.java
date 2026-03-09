class PenDriveExecutor {

    public static void main(String[] args) {

        PenDrive penDriveOne = new PenDrive();

        penDriveOne.brand = "SanDisk";
        penDriveOne.storage = 64;
        penDriveOne.price = 699;
        penDriveOne.type = "USB 3.0";
        penDriveOne.working = true;

        String[] colorsOne = {"Black", "Red", "Blue"};
        penDriveOne.colors = colorsOne;

        String[] devicesOne = {"Laptop", "Desktop Computer", "Smart TV", "Car Audio System"};
        penDriveOne.compatibleDevices = devicesOne;

        String[] vendorsOne = {"Amazon", "Flipkart", "Reliance Digital", "Croma"};
        penDriveOne.vendors = vendorsOne;


        PenDrive penDriveTwo = new PenDrive();

        penDriveTwo.brand = "HP";
        penDriveTwo.storage = 32;
        penDriveTwo.price = 499;
        penDriveTwo.type = "USB 2.0";
        penDriveTwo.working = true;

        String[] colorsTwo = {"Silver", "Black"};
        penDriveTwo.colors = colorsTwo;

        String[] devicesTwo = {"Laptop", "Desktop Computer", "Smart TV"};
        penDriveTwo.compatibleDevices = devicesTwo;

        String[] vendorsTwo = {"Amazon", "Flipkart", "Reliance Digital"};
        penDriveTwo.vendors = vendorsTwo;


        PenDrive penDriveThree = new PenDrive();

        penDriveThree.brand = "Sony";
        penDriveThree.storage = 128;
        penDriveThree.price = 999;
        penDriveThree.type = "USB 3.1";
        penDriveThree.working = true;

        String[] colorsThree = {"Black", "Grey"};
        penDriveThree.colors = colorsThree;

        String[] devicesThree = {"Laptop", "Desktop Computer", "Smart TV", "Gaming Console"};
        penDriveThree.compatibleDevices = devicesThree;

        String[] vendorsThree = {"Amazon", "Croma", "Reliance Digital"};
        penDriveThree.vendors = vendorsThree;


        PenDrive penDriveFour = new PenDrive();

        penDriveFour.brand = "Kingston";
        penDriveFour.storage = 256;
        penDriveFour.price = 1599;
        penDriveFour.type = "USB 3.2";
        penDriveFour.working = true;

        String[] colorsFour = {"Black", "Red"};
        penDriveFour.colors = colorsFour;

        String[] devicesFour = {"Laptop", "Desktop Computer", "Smart TV", "Car Audio System"};
        penDriveFour.compatibleDevices = devicesFour;

        String[] vendorsFour = {"Amazon", "Flipkart", "Croma", "Reliance Digital"};
        penDriveFour.vendors = vendorsFour;


        System.out.println("The brand of the pen drive is " + penDriveOne.brand);
        System.out.println("The storage capacity of the pen drive is " + penDriveOne.storage + " GB");
        System.out.println("The price of the pen drive is " + penDriveOne.price);

        for(String color : penDriveOne.colors){
            System.out.println(color);
        }

        for(String device : penDriveOne.compatibleDevices){
            System.out.println(device);
        }

        for(String vendor : penDriveOne.vendors){
            System.out.println(vendor);
        }


        System.out.println("The brand of the pen drive is " + penDriveTwo.brand);
        System.out.println("The storage capacity of the pen drive is " + penDriveTwo.storage + " GB");
        System.out.println("The price of the pen drive is " + penDriveTwo.price);

        for(String color : penDriveTwo.colors){
            System.out.println(color);
        }

        for(String device : penDriveTwo.compatibleDevices){
            System.out.println(device);
        }

        for(String vendor : penDriveTwo.vendors){
            System.out.println(vendor);
        }


        System.out.println("The brand of the pen drive is " + penDriveThree.brand);
        System.out.println("The storage capacity of the pen drive is " + penDriveThree.storage + " GB");
        System.out.println("The price of the pen drive is " + penDriveThree.price);

        for(String color : penDriveThree.colors){
            System.out.println(color);
        }

        for(String device : penDriveThree.compatibleDevices){
            System.out.println(device);
        }

        for(String vendor : penDriveThree.vendors){
            System.out.println(vendor);
        }


        System.out.println("The brand of the pen drive is " + penDriveFour.brand);
        System.out.println("The storage capacity of the pen drive is " + penDriveFour.storage + " GB");
        System.out.println("The price of the pen drive is " + penDriveFour.price);

        for(String color : penDriveFour.colors){
            System.out.println(color);
        }

        for(String device : penDriveFour.compatibleDevices){
            System.out.println(device);
        }

        for(String vendor : penDriveFour.vendors){
            System.out.println(vendor);
        }

    }
}