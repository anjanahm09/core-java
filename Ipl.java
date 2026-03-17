class Ipl{
       int iplId;
       String iplName;
       String iplLocation;
       Player player;
       
       public void getIplDetails(){
          System.out.println("The Ipl Id is "+ this.iplId);
          System.out.println("The Ipl name is "+this.iplName);
          System.out.println("The Ipl location is "+this.iplLocation);
          this.player.getPlayerDetails();
          System.out.println("..............................");
       }
    }
