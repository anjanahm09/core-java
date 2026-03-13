class BucketRunner {

    public static void main(String[] args) {

        System.out.println("-----------Default Constructor Buckets-----------\n");

        Bucket plasticBucket = new Bucket();
        plasticBucket.material = "Plastic";
        plasticBucket.color = "Blue";
        plasticBucket.capacity = 15;
        plasticBucket.price = 120;
        plasticBucket.hasHandle = true;
        System.out.println("Bucket material is: " + plasticBucket.material);
        System.out.println("Bucket color is: " + plasticBucket.color);
        System.out.println("Bucket capacity is: " + plasticBucket.capacity);
        System.out.println("Bucket price is: " + plasticBucket.price);
        System.out.println("Bucket has handle: " + plasticBucket.hasHandle);

        Bucket steelBucket = new Bucket();
        steelBucket.material = "Steel";
        steelBucket.color = "Silver";
        steelBucket.capacity = 10;
        steelBucket.price = 350;
        steelBucket.hasHandle = true;
        System.out.println("Bucket material is: " + steelBucket.material);
        System.out.println("Bucket color is: " + steelBucket.color);
        System.out.println("Bucket capacity is: " + steelBucket.capacity);
        System.out.println("Bucket price is: " + steelBucket.price);
        System.out.println("Bucket has handle: " + steelBucket.hasHandle);

        Bucket ironBucket = new Bucket();
        ironBucket.material = "Iron";
        ironBucket.color = "Gray";
        ironBucket.capacity = 20;
        ironBucket.price = 400;
        ironBucket.hasHandle = true;
        System.out.println("Bucket material is: " + ironBucket.material);
        System.out.println("Bucket color is: " + ironBucket.color);
        System.out.println("Bucket capacity is: " + ironBucket.capacity);
        System.out.println("Bucket price is: " + ironBucket.price);
        System.out.println("Bucket has handle: " + ironBucket.hasHandle);

        Bucket redBucket = new Bucket();
        redBucket.material = "Plastic";
        redBucket.color = "Red";
        redBucket.capacity = 18;
        redBucket.price = 130;
        redBucket.hasHandle = true;
        System.out.println("Bucket material is: " + redBucket.material);
        System.out.println("Bucket color is: " + redBucket.color);
        System.out.println("Bucket capacity is: " + redBucket.capacity);
        System.out.println("Bucket price is: " + redBucket.price);
        System.out.println("Bucket has handle: " + redBucket.hasHandle);

        Bucket greenBucket = new Bucket();
        greenBucket.material = "Plastic";
        greenBucket.color = "Green";
        greenBucket.capacity = 16;
        greenBucket.price = 140;
        greenBucket.hasHandle = true;
        System.out.println("Bucket material is: " + greenBucket.material);
        System.out.println("Bucket color is: " + greenBucket.color);
        System.out.println("Bucket capacity is: " + greenBucket.capacity);
        System.out.println("Bucket price is: " + greenBucket.price);
        System.out.println("Bucket has handle: " + greenBucket.hasHandle);

        Bucket yellowBucket = new Bucket();
        yellowBucket.material = "Plastic";
        yellowBucket.color = "Yellow";
        yellowBucket.capacity = 12;
        yellowBucket.price = 115;
        yellowBucket.hasHandle = true;
        System.out.println("Bucket material is: " + yellowBucket.material);
        System.out.println("Bucket color is: " + yellowBucket.color);
        System.out.println("Bucket capacity is: " + yellowBucket.capacity);
        System.out.println("Bucket price is: " + yellowBucket.price);
        System.out.println("Bucket has handle: " + yellowBucket.hasHandle);

        Bucket blackBucket = new Bucket();
        blackBucket.material = "Plastic";
        blackBucket.color = "Black";
        blackBucket.capacity = 17;
        blackBucket.price = 150;
        blackBucket.hasHandle = true;
        System.out.println("Bucket material is: " + blackBucket.material);
        System.out.println("Bucket color is: " + blackBucket.color);
        System.out.println("Bucket capacity is: " + blackBucket.capacity);
        System.out.println("Bucket price is: " + blackBucket.price);
        System.out.println("Bucket has handle: " + blackBucket.hasHandle);

        Bucket whiteBucket = new Bucket();
        whiteBucket.material = "Plastic";
        whiteBucket.color = "White";
        whiteBucket.capacity = 14;
        whiteBucket.price = 125;
        whiteBucket.hasHandle = true;
        System.out.println("Bucket material is: " + whiteBucket.material);
        System.out.println("Bucket color is: " + whiteBucket.color);
        System.out.println("Bucket capacity is: " + whiteBucket.capacity);
        System.out.println("Bucket price is: " + whiteBucket.price);
        System.out.println("Bucket has handle: " + whiteBucket.hasHandle);

        Bucket pinkBucket = new Bucket();
        pinkBucket.material = "Plastic";
        pinkBucket.color = "Pink";
        pinkBucket.capacity = 13;
        pinkBucket.price = 118;
        pinkBucket.hasHandle = true;
        System.out.println("Bucket material is: " + pinkBucket.material);
        System.out.println("Bucket color is: " + pinkBucket.color);
        System.out.println("Bucket capacity is: " + pinkBucket.capacity);
        System.out.println("Bucket price is: " + pinkBucket.price);
        System.out.println("Bucket has handle: " + pinkBucket.hasHandle);

        Bucket orangeBucket = new Bucket();
        orangeBucket.material = "Plastic";
        orangeBucket.color = "Orange";
        orangeBucket.capacity = 19;
        orangeBucket.price = 160;
        orangeBucket.hasHandle = true;
        System.out.println("Bucket material is: " + orangeBucket.material);
        System.out.println("Bucket color is: " + orangeBucket.color);
        System.out.println("Bucket capacity is: " + orangeBucket.capacity);
        System.out.println("Bucket price is: " + orangeBucket.price);
        System.out.println("Bucket has handle: " + orangeBucket.hasHandle);


        System.out.println("\n-----------Parameterized Constructor Buckets-----------");

        Bucket plasticBucket1 = new Bucket("Plastic","Blue",15,120,true);
        System.out.println("Bucket material is: " + plasticBucket1.material);
        System.out.println("Bucket color is: " + plasticBucket1.color);
        System.out.println("Bucket capacity is: " + plasticBucket1.capacity);
        System.out.println("Bucket price is: " + plasticBucket1.price);
        System.out.println("Bucket has handle: " + plasticBucket1.hasHandle);

        Bucket steelBucket1 = new Bucket("Steel","Silver",10,350,true);
        System.out.println("Bucket material is: " + steelBucket1.material);
        System.out.println("Bucket color is: " + steelBucket1.color);
        System.out.println("Bucket capacity is: " + steelBucket1.capacity);
        System.out.println("Bucket price is: " + steelBucket1.price);
        System.out.println("Bucket has handle: " + steelBucket1.hasHandle);

        Bucket ironBucket1 = new Bucket("Iron","Gray",20,400,true);
        System.out.println("Bucket material is: " + ironBucket1.material);
        System.out.println("Bucket color is: " + ironBucket1.color);
        System.out.println("Bucket capacity is: " + ironBucket1.capacity);
        System.out.println("Bucket price is: " + ironBucket1.price);
        System.out.println("Bucket has handle: " + ironBucket1.hasHandle);

        Bucket redBucket1 = new Bucket("Plastic","Red",18,130,true);
        System.out.println("Bucket material is: " + redBucket1.material);
        System.out.println("Bucket color is: " + redBucket1.color);
        System.out.println("Bucket capacity is: " + redBucket1.capacity);
        System.out.println("Bucket price is: " + redBucket1.price);
        System.out.println("Bucket has handle: " + redBucket1.hasHandle);

        Bucket greenBucket1 = new Bucket("Plastic","Green",16,140,true);
        System.out.println("Bucket material is: " + greenBucket1.material);
        System.out.println("Bucket color is: " + greenBucket1.color);
        System.out.println("Bucket capacity is: " + greenBucket1.capacity);
        System.out.println("Bucket price is: " + greenBucket1.price);
        System.out.println("Bucket has handle: " + greenBucket1.hasHandle);

                Bucket purpleBucket = new Bucket();
        purpleBucket.material = "Plastic";
        purpleBucket.color = "Purple";
        purpleBucket.capacity = 11;
        purpleBucket.price = 110;
        purpleBucket.hasHandle = true;
        System.out.println("Bucket material is: " + purpleBucket.material);
        System.out.println("Bucket color is: " + purpleBucket.color);
        System.out.println("Bucket capacity is: " + purpleBucket.capacity);
        System.out.println("Bucket price is: " + purpleBucket.price);
        System.out.println("Bucket has handle: " + purpleBucket.hasHandle);

        Bucket navyBucket = new Bucket();
        navyBucket.material = "Plastic";
        navyBucket.color = "Navy";
        navyBucket.capacity = 20;
        navyBucket.price = 170;
        navyBucket.hasHandle = true;
        System.out.println("Bucket material is: " + navyBucket.material);
        System.out.println("Bucket color is: " + navyBucket.color);
        System.out.println("Bucket capacity is: " + navyBucket.capacity);
        System.out.println("Bucket price is: " + navyBucket.price);
        System.out.println("Bucket has handle: " + navyBucket.hasHandle);

        Bucket skyBucket = new Bucket();
        skyBucket.material = "Plastic";
        skyBucket.color = "Sky Blue";
        skyBucket.capacity = 14;
        skyBucket.price = 122;
        skyBucket.hasHandle = true;
        System.out.println("Bucket material is: " + skyBucket.material);
        System.out.println("Bucket color is: " + skyBucket.color);
        System.out.println("Bucket capacity is: " + skyBucket.capacity);
        System.out.println("Bucket price is: " + skyBucket.price);
        System.out.println("Bucket has handle: " + skyBucket.hasHandle);

        Bucket tealBucket = new Bucket();
        tealBucket.material = "Plastic";
        tealBucket.color = "Teal";
        tealBucket.capacity = 13;
        tealBucket.price = 119;
        tealBucket.hasHandle = true;
        System.out.println("Bucket material is: " + tealBucket.material);
        System.out.println("Bucket color is: " + tealBucket.color);
        System.out.println("Bucket capacity is: " + tealBucket.capacity);
        System.out.println("Bucket price is: " + tealBucket.price);
        System.out.println("Bucket has handle: " + tealBucket.hasHandle);

        Bucket brownBucket = new Bucket();
        brownBucket.material = "Plastic";
        brownBucket.color = "Brown";
        brownBucket.capacity = 16;
        brownBucket.price = 145;
        brownBucket.hasHandle = true;
        System.out.println("Bucket material is: " + brownBucket.material);
        System.out.println("Bucket color is: " + brownBucket.color);
        System.out.println("Bucket capacity is: " + brownBucket.capacity);
        System.out.println("Bucket price is: " + brownBucket.price);
        System.out.println("Bucket has handle: " + brownBucket.hasHandle);

        Bucket beigeBucket = new Bucket();
        beigeBucket.material = "Plastic";
        beigeBucket.color = "Beige";
        beigeBucket.capacity = 12;
        beigeBucket.price = 108;
        beigeBucket.hasHandle = true;
        System.out.println("Bucket material is: " + beigeBucket.material);
        System.out.println("Bucket color is: " + beigeBucket.color);
        System.out.println("Bucket capacity is: " + beigeBucket.capacity);
        System.out.println("Bucket price is: " + beigeBucket.price);
        System.out.println("Bucket has handle: " + beigeBucket.hasHandle);

        Bucket limeBucket = new Bucket();
        limeBucket.material = "Plastic";
        limeBucket.color = "Lime";
        limeBucket.capacity = 17;
        limeBucket.price = 152;
        limeBucket.hasHandle = true;
        System.out.println("Bucket material is: " + limeBucket.material);
        System.out.println("Bucket color is: " + limeBucket.color);
        System.out.println("Bucket capacity is: " + limeBucket.capacity);
        System.out.println("Bucket price is: " + limeBucket.price);
        System.out.println("Bucket has handle: " + limeBucket.hasHandle);

        Bucket oliveBucket = new Bucket();
        oliveBucket.material = "Plastic";
        oliveBucket.color = "Olive";
        oliveBucket.capacity = 18;
        oliveBucket.price = 158;
        oliveBucket.hasHandle = true;
        System.out.println("Bucket material is: " + oliveBucket.material);
        System.out.println("Bucket color is: " + oliveBucket.color);
        System.out.println("Bucket capacity is: " + oliveBucket.capacity);
        System.out.println("Bucket price is: " + oliveBucket.price);
        System.out.println("Bucket has handle: " + oliveBucket.hasHandle);

        Bucket maroonBucket = new Bucket();
        maroonBucket.material = "Plastic";
        maroonBucket.color = "Maroon";
        maroonBucket.capacity = 19;
        maroonBucket.price = 162;
        maroonBucket.hasHandle = true;
        System.out.println("Bucket material is: " + maroonBucket.material);
        System.out.println("Bucket color is: " + maroonBucket.color);
        System.out.println("Bucket capacity is: " + maroonBucket.capacity);
        System.out.println("Bucket price is: " + maroonBucket.price);
        System.out.println("Bucket has handle: " + maroonBucket.hasHandle);

        Bucket cyanBucket = new Bucket();
        cyanBucket.material = "Plastic";
        cyanBucket.color = "Cyan";
        cyanBucket.capacity = 13;
        cyanBucket.price = 118;
        cyanBucket.hasHandle = true;
        System.out.println("Bucket material is: " + cyanBucket.material);
        System.out.println("Bucket color is: " + cyanBucket.color);
        System.out.println("Bucket capacity is: " + cyanBucket.capacity);
        System.out.println("Bucket price is: " + cyanBucket.price);
        System.out.println("Bucket has handle: " + cyanBucket.hasHandle);

        Bucket coralBucket = new Bucket();
        coralBucket.material = "Plastic";
        coralBucket.color = "Coral";
        coralBucket.capacity = 15;
        coralBucket.price = 135;
        coralBucket.hasHandle = true;
        System.out.println("Bucket material is: " + coralBucket.material);
        System.out.println("Bucket color is: " + coralBucket.color);
        System.out.println("Bucket capacity is: " + coralBucket.capacity);
        System.out.println("Bucket price is: " + coralBucket.price);
        System.out.println("Bucket has handle: " + coralBucket.hasHandle);

        Bucket indigoBucket = new Bucket();
        indigoBucket.material = "Plastic";
        indigoBucket.color = "Indigo";
        indigoBucket.capacity = 16;
        indigoBucket.price = 142;
        indigoBucket.hasHandle = true;
        System.out.println("Bucket material is: " + indigoBucket.material);
        System.out.println("Bucket color is: " + indigoBucket.color);
        System.out.println("Bucket capacity is: " + indigoBucket.capacity);
        System.out.println("Bucket price is: " + indigoBucket.price);
        System.out.println("Bucket has handle: " + indigoBucket.hasHandle);

        Bucket lavenderBucket = new Bucket();
        lavenderBucket.material = "Plastic";
        lavenderBucket.color = "Lavender";
        lavenderBucket.capacity = 14;
        lavenderBucket.price = 126;
        lavenderBucket.hasHandle = true;
        System.out.println("Bucket material is: " + lavenderBucket.material);
        System.out.println("Bucket color is: " + lavenderBucket.color);
        System.out.println("Bucket capacity is: " + lavenderBucket.capacity);
        System.out.println("Bucket price is: " + lavenderBucket.price);
        System.out.println("Bucket has handle: " + lavenderBucket.hasHandle);

        Bucket mintBucket = new Bucket();
        mintBucket.material = "Plastic";
        mintBucket.color = "Mint";
        mintBucket.capacity = 12;
        mintBucket.price = 112;
        mintBucket.hasHandle = true;
        System.out.println("Bucket material is: " + mintBucket.material);
        System.out.println("Bucket color is: " + mintBucket.color);
        System.out.println("Bucket capacity is: " + mintBucket.capacity);
        System.out.println("Bucket price is: " + mintBucket.price);
        System.out.println("Bucket has handle: " + mintBucket.hasHandle);

        Bucket charcoalBucket = new Bucket();
        charcoalBucket.material = "Plastic";
        charcoalBucket.color = "Charcoal";
        charcoalBucket.capacity = 20;
        charcoalBucket.price = 175;
        charcoalBucket.hasHandle = true;
        System.out.println("Bucket material is: " + charcoalBucket.material);
        System.out.println("Bucket color is: " + charcoalBucket.color);
        System.out.println("Bucket capacity is: " + charcoalBucket.capacity);
        System.out.println("Bucket price is: " + charcoalBucket.price);
        System.out.println("Bucket has handle: " + charcoalBucket.hasHandle);


        Bucket yellowBucket1 = new Bucket("Plastic","Yellow",12,115,true);
        System.out.println("Bucket material is: " + yellowBucket1.material);
        System.out.println("Bucket color is: " + yellowBucket1.color);
        System.out.println("Bucket capacity is: " + yellowBucket1.capacity);
        System.out.println("Bucket price is: " + yellowBucket1.price);
        System.out.println("Bucket has handle: " + yellowBucket1.hasHandle);

        Bucket blackBucket1 = new Bucket("Plastic","Black",17,150,true);
        System.out.println("Bucket material is: " + blackBucket1.material);
        System.out.println("Bucket color is: " + blackBucket1.color);
        System.out.println("Bucket capacity is: " + blackBucket1.capacity);
        System.out.println("Bucket price is: " + blackBucket1.price);
        System.out.println("Bucket has handle: " + blackBucket1.hasHandle);

        Bucket whiteBucket1 = new Bucket("Plastic","White",14,125,true);
        System.out.println("Bucket material is: " + whiteBucket1.material);
        System.out.println("Bucket color is: " + whiteBucket1.color);
        System.out.println("Bucket capacity is: " + whiteBucket1.capacity);
        System.out.println("Bucket price is: " + whiteBucket1.price);
        System.out.println("Bucket has handle: " + whiteBucket1.hasHandle);

        Bucket pinkBucket1 = new Bucket("Plastic","Pink",13,118,true);
        System.out.println("Bucket material is: " + pinkBucket1.material);
        System.out.println("Bucket color is: " + pinkBucket1.color);
        System.out.println("Bucket capacity is: " + pinkBucket1.capacity);
        System.out.println("Bucket price is: " + pinkBucket1.price);
        System.out.println("Bucket has handle: " + pinkBucket1.hasHandle);

        Bucket orangeBucket1 = new Bucket("Plastic","Orange",19,160,true);
        System.out.println("Bucket material is: " + orangeBucket1.material);
        System.out.println("Bucket color is: " + orangeBucket1.color);
        System.out.println("Bucket capacity is: " + orangeBucket1.capacity);
        System.out.println("Bucket price is: " + orangeBucket1.price);
        System.out.println("Bucket has handle: " + orangeBucket1.hasHandle);

    }
}