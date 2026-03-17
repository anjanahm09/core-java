class Pc{
       int pcId;
       String pcName;
       String pcLocation;
       Hardware hardware;
       
       public void getPcDetails(){
          System.out.println("The Pc Id is "+ this.pcId);
          System.out.println("The Pc name is "+this.pcName);
          System.out.println("The Pc location is "+this.pcLocation);
          this.hardware.getHardwareDetails();
          System.out.println("..............................");
       }
    }
