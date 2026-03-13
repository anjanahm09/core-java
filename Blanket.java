class Blanket {

    String brand;
    String material;
    String color;
    int size;
    boolean isSoft;
    int price;

    Blanket() {
        System.out.println("Default constructor invoked");
    }

    Blanket(String brand, String material, String color, int size, boolean isSoft, int price) {

        this.brand = brand;
        this.material = material;
        this.color = color;
        this.size = size;
        this.isSoft = isSoft;
        this.price = price;
    }
}