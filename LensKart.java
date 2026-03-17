class LensKart{
       int lenskartId;
       String lenskartName;
       String lenskartLocation;
       Frame frame;
       
       public void getLensKartDetails(){
          System.out.println("The LensKart Id is "+ this.lenskartId);
          System.out.println("The LensKart name is "+this.lenskartName);
          System.out.println("The LensKart location is "+this.lenskartLocation);
          this.frame.getFrameDetails();
          System.out.println("..............................");
       }
    }
