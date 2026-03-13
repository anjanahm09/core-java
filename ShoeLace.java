class ShoeLace {

    String brand;
    String color;
    int length; 
    String material;
    boolean isRound;
    boolean isElastic;
    String tipMaterial;
    boolean isWaterProof;
    String origin;
    int price;
    boolean isReflective;
    String designPattern;
    int durability; 
    boolean isHandMade;
    String gender; 
    int thickness; 
    String packagingType;
    boolean isEcoFriendly;
    boolean isLimitedEdition;
    boolean isStretchable;

    ShoeLace() {
        System.out.println("Default constructor invoked");
    }

    ShoeLace(String brand, String color, int length, String material, boolean isRound, boolean isElastic,
             String tipMaterial, boolean isWaterProof, String origin, int price, boolean isReflective,
             String designPattern, int durability, boolean isHandMade, String gender, int thickness,
             String packagingType, boolean isEcoFriendly, boolean isLimitedEdition, boolean isStretchable) {

        this.brand = brand;
        this.color = color;
        this.length = length;
        this.material = material;
        this.isRound = isRound;
        this.isElastic = isElastic;
        this.tipMaterial = tipMaterial;
        this.isWaterProof = isWaterProof;
        this.origin = origin;
        this.price = price;
        this.isReflective = isReflective;
        this.designPattern = designPattern;
        this.durability = durability;
        this.isHandMade = isHandMade;
        this.gender = gender;
        this.thickness = thickness;
        this.packagingType = packagingType;
        this.isEcoFriendly = isEcoFriendly;
        this.isLimitedEdition = isLimitedEdition;
        this.isStretchable = isStretchable;
    }
}

