class Coffee {

    String type;
    int price;

    Coffee() {
        System.out.println("Default constructor invoked");
    }

    Coffee(String type, int price) {
        this.type = type;
        this.price = price;
    }
}