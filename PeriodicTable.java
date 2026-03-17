class PeriodicTable{
       int periodictableId;
       String periodictableName;
       String periodictableLocation;
       Element element;
       
       public void getPeriodicTableDetails(){
          System.out.println("The PeriodicTable Id is "+ this.periodictableId);
          System.out.println("The PeriodicTable name is "+this.periodictableName);
          System.out.println("The PeriodicTable location is "+this.periodictableLocation);
          this.element.getElementDetails();
          System.out.println("..............................");
       }
    }
