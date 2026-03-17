class VVPuram{
       int vvpuramId;
       String vvpuramName;
       String vvpuramLocation;
       FoodStreet foodstreet;
       
       public void getVVPuramDetails(){
          System.out.println("The VVPuram Id is "+ this.vvpuramId);
          System.out.println("The VVPuram name is "+this.vvpuramName);
          System.out.println("The VVPuram location is "+this.vvpuramLocation);
          this.foodstreet.getFoodStreetDetails();
          System.out.println("..............................");
       }
    }