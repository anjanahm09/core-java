class Bracelet {

    String brand;
    String material;
    String color;
    double weight;
    double price;
    String type;
    String design;
    boolean isAdjustable;
    String size;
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

    Bracelet() {
        System.out.println("Default constructor invoked");
    }

    Bracelet(String brand,String material,String color,double weight,double price,String type,String design,boolean isAdjustable,String size,String origin,String plating,boolean isHandmade,int warranty,String stoneType,String claspType,boolean isWaterProof,String gender,int rating,String shape,boolean isLimitedEdition) {

        this.brand = brand;
        this.material = material;
        this.color = color;
        this.weight = weight;
        this.price = price;
        this.type = type;
        this.design = design;
        this.isAdjustable = isAdjustable;
        this.size = size;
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