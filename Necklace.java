class Necklace {
    String brand;
    String material;
    String color;
    int length;
    int price;
    String type;
    String design;
    boolean isAdjustable;
    String origin;
    String plating;
    boolean isHandmade;
    int warranty;
    String stoneType;
    String claspType;
    boolean isWaterProof;
    String gender;
    int rating;
    String shape;
    boolean isLimitedEdition;

    Necklace() {
        System.out.println("Default constructor invoked");
    }

    Necklace(String brand, String material, String color, int length, int price, String type, String design,
             boolean isAdjustable, String origin, String plating, boolean isHandmade, int warranty,
             String stoneType, String claspType, boolean isWaterProof, String gender, int rating, String shape,
             boolean isLimitedEdition) {

        this.brand = brand;
        this.material = material;
        this.color = color;
        this.length = length;
        this.price = price;
        this.type = type;
        this.design = design;
        this.isAdjustable = isAdjustable;
        this.origin = origin;
        this.plating = plating;
        this.isHandmade = isHandmade;
        this.warranty = warranty;
        this.stoneType = stoneType;
        this.claspType = claspType;
        this.isWaterProof = isWaterProof;
        this.gender = gender;
        this.rating = rating;
        this.shape = shape;
        this.isLimitedEdition = isLimitedEdition;
    }
}

