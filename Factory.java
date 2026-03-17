class Factory{
       int factoryId;
       String factoryName;
       String factoryLocation;
       Machine machine;
       
       public void getFactoryDetails(){
          System.out.println("The Factory Id is "+ this.factoryId);
          System.out.println("The Factory name is "+this.factoryName);
          System.out.println("The Factory location is "+this.factoryLocation);
          this.machine.getMachineDetails();
          System.out.println("..............................");
       }
    }