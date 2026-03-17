class Universe{
       int universeId;
       String universeName;
       String universeLocation;
       Earth earth;
       
       public void getUniverseDetails(){
          System.out.println("The Universe Id is "+ this.universeId);
          System.out.println("The Universe name is "+this.universeName);
          System.out.println("The Universe location is "+this.universeLocation);
          this.earth.getEarthDetails();
          System.out.println("..............................");
       }
    }