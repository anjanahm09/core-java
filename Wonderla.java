class Wonderla{
       int wonderlaId;
       String wonderlaName;
       String wonderlaLocation;
       LazyPool lazypool;
       
       public void getWonderlaDetails(){
          System.out.println("The Wonderla Id is "+ this.wonderlaId);
          System.out.println("The Wonderla name is "+this.wonderlaName);
          System.out.println("The Wonderla location is "+this.wonderlaLocation);
          this.lazypool.getLazyPoolDetails();
          System.out.println("..............................");
       }
    }
