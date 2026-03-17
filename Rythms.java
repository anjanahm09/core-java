class Rythms{
       int rythmsId;
       String rythmsName;
       String rythmsLocation;
       MusicInstrument musicinstrument;
       
       public void getRythmsDetails(){
          System.out.println("The Rythms Id is "+ this.rythmsId);
          System.out.println("The Rythms name is "+this.rythmsName);
          System.out.println("The Rythms location is "+this.rythmsLocation);
          this.musicinstrument.getMusicInstrumentDetails();
          System.out.println("..............................");
       }
    }