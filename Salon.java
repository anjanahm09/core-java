class Salon{
       int salonId;
       String salonName;
       String salonLocation;
       Service service;
       
       public void getSalonDetails(){
          System.out.println("The Salon Id is "+ this.salonId);
          System.out.println("The Salon name is "+this.salonName);
          System.out.println("The Salon location is "+this.salonLocation);
          this.service.getServiceDetails();
          System.out.println("..............................");
       }
    }