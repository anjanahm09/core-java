class CCd{
       int ccdId;
       String ccdName;
       String ccdLocation;
       Coffee coffee;
       
       public void getCCdDetails(){
          System.out.println("The CCd Id is "+ this.ccdId);
          System.out.println("The CCd name is "+this.ccdName);
          System.out.println("The CCd location is "+this.ccdLocation);
          this.coffee.getCoffeeDetails();
          System.out.println("..............................");
       }
    }