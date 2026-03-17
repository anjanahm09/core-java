class Museum{
       int museumId;
       String museumName;
       String museumLocation;
       Diamond diamond;
       
       public void getMuseumDetails(){
          System.out.println("The Museum Id is "+ this.museumId);
          System.out.println("The Museum name is "+this.museumName);
          System.out.println("The Museum location is "+this.museumLocation);
          this.diamond.getDiamondDetails();
          System.out.println("..............................");
       }
    }
