class HotelExecutor{
    public static void main(String[] hotels){
	   Hotel hotel = new Hotel();
	   hotel.hotelId = 1;
	   hotel.hotelName = "Narmada";
	   hotel.hotelAddress = "JP Nagar";
	   hotel.hotelOwner = "Manju";
	   
	   Floor floor = new Floor();
	   floor.floorId = 1;
	   hotel.floor = floor;
	   
	   hotel.getHotelDetails();
	
	}
}