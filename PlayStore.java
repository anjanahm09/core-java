class PlayStore{
       int playstoreId;
       String playstoreName;
       String playstoreLocation;
       Application application;
       
       public void getPlayStoreDetails(){
          System.out.println("The PlayStore Id is "+ this.playstoreId);
          System.out.println("The PlayStore name is "+this.playstoreName);
          System.out.println("The PlayStore location is "+this.playstoreLocation);
          this.application.getApplicationDetails();
          System.out.println("..............................");
       }
    }
