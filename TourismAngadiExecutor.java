class TourismAngadiExecutor{
   public static void main(String[] args){

      TourismAngadi tourismangadi1 = new TourismAngadi();
      tourismangadi1.tourismangadiId = 1;
      tourismangadi1.tourismangadiName = "MakeMyTrip";
      tourismangadi1.tourismangadiLocation = "Bangalore";

      Package package1 = new Package();
      package1.packageName = "Goa Beach Holiday";
      package1.packageType = "Domestic";
      package1.packageCategory = "Beach";
      package1.packageDetail = "3 Days Goa Trip";
      package1.packageValue = 15000;
      tourismangadi1.packages = package1;

      TourismAngadi tourismangadi2 = new TourismAngadi();
      tourismangadi2.tourismangadiId = 2;
      tourismangadi2.tourismangadiName = "Thomas Cook";
      tourismangadi2.tourismangadiLocation = "Mumbai";

      Package package2 = new Package();
      package2.packageName = "Kerala Backwater Tour";
      package2.packageType = "Domestic";
      package2.packageCategory = "Nature";
      package2.packageDetail = "Houseboat Experience";
      package2.packageValue = 18000;
      tourismangadi2.packages = package2;

      TourismAngadi tourismangadi3 = new TourismAngadi();
      tourismangadi3.tourismangadiId = 3;
      tourismangadi3.tourismangadiName = "Yatra";
      tourismangadi3.tourismangadiLocation = "Delhi";

      Package package3 = new Package();
      package3.packageName = "Manali Snow Trip";
      package3.packageType = "Domestic";
      package3.packageCategory = "Hill Station";
      package3.packageDetail = "5 Days Manali Tour";
      package3.packageValue = 20000;
      tourismangadi3.packages = package3;

      TourismAngadi tourismangadi4 = new TourismAngadi();
      tourismangadi4.tourismangadiId = 4;
      tourismangadi4.tourismangadiName = "ClearTrip";
      tourismangadi4.tourismangadiLocation = "Hyderabad";

      Package package4 = new Package();
      package4.packageName = "Ooty Hill Package";
      package4.packageType = "Domestic";
      package4.packageCategory = "Hill Station";
      package4.packageDetail = "3 Days Ooty Trip";
      package4.packageValue = 12000;
      tourismangadi4.packages = package4;

      TourismAngadi tourismangadi5 = new TourismAngadi();
      tourismangadi5.tourismangadiId = 5;
      tourismangadi5.tourismangadiName = "SOTC";
      tourismangadi5.tourismangadiLocation = "Pune";

      Package package5 = new Package();
      package5.packageName = "Dubai Luxury Tour";
      package5.packageType = "International";
      package5.packageCategory = "Luxury";
      package5.packageDetail = "4 Days Dubai Tour";
      package5.packageValue = 65000;
      tourismangadi5.packages = package5;

      TourismAngadi tourismangadi6 = new TourismAngadi();
      tourismangadi6.tourismangadiId = 6;
      tourismangadi6.tourismangadiName = "Kesari Tours";
      tourismangadi6.tourismangadiLocation = "Mumbai";

      Package package6 = new Package();
      package6.packageName = "Singapore City Tour";
      package6.packageType = "International";
      package6.packageCategory = "City";
      package6.packageDetail = "4 Days Singapore Trip";
      package6.packageValue = 70000;
      tourismangadi6.packages = package6;

      TourismAngadi tourismangadi7 = new TourismAngadi();
      tourismangadi7.tourismangadiId = 7;
      tourismangadi7.tourismangadiName = "Cox & Kings";
      tourismangadi7.tourismangadiLocation = "Delhi";

      Package package7 = new Package();
      package7.packageName = "Thailand Holiday";
      package7.packageType = "International";
      package7.packageCategory = "Beach";
      package7.packageDetail = "5 Days Thailand Trip";
      package7.packageValue = 60000;
      tourismangadi7.packages = package7;

      TourismAngadi tourismangadi8 = new TourismAngadi();
      tourismangadi8.tourismangadiId = 8;
      tourismangadi8.tourismangadiName = "Veena World";
      tourismangadi8.tourismangadiLocation = "Mumbai";

      Package package8 = new Package();
      package8.packageName = "Kashmir Paradise";
      package8.packageType = "Domestic";
      package8.packageCategory = "Hill Station";
      package8.packageDetail = "6 Days Kashmir Tour";
      package8.packageValue = 32000;
      tourismangadi8.packages = package8;

      TourismAngadi tourismangadi9 = new TourismAngadi();
      tourismangadi9.tourismangadiId = 9;
      tourismangadi9.tourismangadiName = "Akbar Travels";
      tourismangadi9.tourismangadiLocation = "Kerala";

      Package package9 = new Package();
      package9.packageName = "Maldives Honeymoon";
      package9.packageType = "International";
      package9.packageCategory = "Luxury";
      package9.packageDetail = "4 Days Maldives";
      package9.packageValue = 120000;
      tourismangadi9.packages = package9;

      TourismAngadi tourismangadi10 = new TourismAngadi();
      tourismangadi10.tourismangadiId = 10;
      tourismangadi10.tourismangadiName = "Club Mahindra";
      tourismangadi10.tourismangadiLocation = "Chennai";

      Package package10 = new Package();
      package10.packageName = "Coorg Nature Trip";
      package10.packageType = "Domestic";
      package10.packageCategory = "Nature";
      package10.packageDetail = "3 Days Coorg Tour";
      package10.packageValue = 10000;
      tourismangadi10.packages = package10;


      tourismangadi1.getTourismAngadiDetails();
      tourismangadi2.getTourismAngadiDetails();
      tourismangadi3.getTourismAngadiDetails();
      tourismangadi4.getTourismAngadiDetails();
      tourismangadi5.getTourismAngadiDetails();
      tourismangadi6.getTourismAngadiDetails();
      tourismangadi7.getTourismAngadiDetails();
      tourismangadi8.getTourismAngadiDetails();
      tourismangadi9.getTourismAngadiDetails();
      tourismangadi10.getTourismAngadiDetails();
      tourismangadi11.getTourismAngadiDetails();
      tourismangadi12.getTourismAngadiDetails();
      tourismangadi13.getTourismAngadiDetails();
      tourismangadi14.getTourismAngadiDetails();
      tourismangadi15.getTourismAngadiDetails();
      tourismangadi16.getTourismAngadiDetails();
      tourismangadi17.getTourismAngadiDetails();
      tourismangadi18.getTourismAngadiDetails();
      tourismangadi19.getTourismAngadiDetails();
      tourismangadi20.getTourismAngadiDetails();
   }
}