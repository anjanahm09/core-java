class ProductionHouse{
       int productionhouseId;
       String productionhouseName;
       String productionhouseLocation;
       Movie movie;
       
       public void getProductionHouseDetails(){
          System.out.println("The ProductionHouse Id is "+ this.productionhouseId);
          System.out.println("The ProductionHouse name is "+this.productionhouseName);
          System.out.println("The ProductionHouse location is "+this.productionhouseLocation);
          this.movie.getMovieDetails();
          System.out.println("..............................");
       }
    }
