class Government{
       int governmentId;
       String governmentName;
       String governmentLocation;
       Polocy polocy;
       
       public void getGovernmentDetails(){
          System.out.println("The Government Id is "+ this.governmentId);
          System.out.println("The Government name is "+this.governmentName);
          System.out.println("The Government location is "+this.governmentLocation);
          this.polocy.getPolocyDetails();
          System.out.println("..............................");
       }
    }