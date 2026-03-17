class BigDaddy{
       int bigdaddyId;
       String bigdaddyName;
       String bigdaddyLocation;
       Cassino cassino;
       
       public void getBigDaddyDetails(){
          System.out.println("The BigDaddy Id is "+ this.bigdaddyId);
          System.out.println("The BigDaddy name is "+this.bigdaddyName);
          System.out.println("The BigDaddy location is "+this.bigdaddyLocation);
          this.cassino.getCassinoDetails();
          System.out.println("..............................");
       }
    }
