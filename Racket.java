class Racket {

    String brand;
    double weight;
    String material;
    String sportType;
    int gripSize;
    String color;
    double length;
    boolean isProfessional;
    int stringCount;
    double price;

    Racket() {
        System.out.println("Default constructor invoked");
    }

    Racket(String brand,double weight,String material,String sportType,int gripSize,String color,double length,boolean isProfessional,int stringCount,double price){
        this.brand=brand;
        this.weight=weight;
        this.material=material;
        this.sportType=sportType;
        this.gripSize=gripSize;
        this.color=color;
        this.length=length;
        this.isProfessional=isProfessional;
        this.stringCount=stringCount;
        this.price=price;
    }
}