class Tv{
       int tvId;
       String tvName;
       String tvLocation;
       Channel channel;
       
       public void getTvDetails(){
          System.out.println("The Tv Id is "+ this.tvId);
          System.out.println("The Tv name is "+this.tvName);
          System.out.println("The Tv location is "+this.tvLocation);
          this.channel.getChannelDetails();
          System.out.println("..............................");
       }
    }
