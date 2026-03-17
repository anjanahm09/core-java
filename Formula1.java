class Formula1{
       int formula1Id;
       String formula1Name;
       String formula1Location;
       Franchise franchise;
       
       public void getFormula1Details(){
          System.out.println("The Formula1 Id is "+ this.formula1Id);
          System.out.println("The Formula1 name is "+this.formula1Name);
          System.out.println("The Formula1 location is "+this.formula1Location);
          this.franchise.getFranchiseDetails();
          System.out.println("..............................");
       }
    }
