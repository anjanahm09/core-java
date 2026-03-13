class Helmet {

    String brand;
    String color;
    int size;

    Helmet() {
        System.out.println("Default constructor invoked");
    }

    Helmet(String brand, String color, int size) {
        this.brand = brand;
        this.color = color;
        this.size = size;
    }
}