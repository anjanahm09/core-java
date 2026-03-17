class Groww{
       int growwId;
       String growwName;
       String growwLocation;
       Stock stock;
       
       public void getGrowwDetails(){
          System.out.println("The Groww Id is "+ this.growwId);
          System.out.println("The Groww name is "+this.growwName);
          System.out.println("The Groww location is "+this.growwLocation);
          this.stock.getStockDetails();
          System.out.println("..............................");
       }
    }
