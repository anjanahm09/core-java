class SpotifyRunner{
     
	 public static void main(String[] account){
		 
		 Spotify spotify = new Spotify();
		 
		 SpotifyAccount listenerOne = new SpotifyAccount();
		     listenerOne.setListenerId(101);
			 listenerOne.setListenerName("Kabir");
			 listenerOne.setEmail("kabir@gmail.com");
			 listenerOne.setCountry("India");
			 listenerOne.setFavoriteArtist("Arijit Singh");
			 listenerOne.setSubscriptionType("Premium");
			 listenerOne.setPlaylistCount(8);
			 
			 boolean ref = spotify.createSpotifyAccount(listenerOne);
			 System.out.println(ref);
			 spotify.getListenerDetails();
			 
			 
		 SpotifyAccount listenerTwo = new SpotifyAccount();
		     listenerTwo.setListenerId(102);
			 listenerTwo.setListenerName("Neha");
			 listenerTwo.setEmail("neha@gmail.com");
			 listenerTwo.setCountry("Singapore");
			 listenerTwo.setFavoriteArtist("Taylor Swift");
			 listenerTwo.setSubscriptionType("Free");
			 listenerTwo.setPlaylistCount(4);
			 
			 ref = spotify.createSpotifyAccount(listenerTwo);
			 System.out.println(ref);
			 spotify.getListenerDetails();
			 
			 
		 SpotifyAccount listenerThree = new SpotifyAccount();
		     listenerThree.setListenerId(103);
			 listenerThree.setListenerName("Aditya");
			 listenerThree.setEmail("adi@gmail.com");
			 listenerThree.setCountry("Australia");
			 listenerThree.setFavoriteArtist("The Weeknd");
			 listenerThree.setSubscriptionType("Premium");
			 listenerThree.setPlaylistCount(12);
			 
			 ref = spotify.createSpotifyAccount(listenerThree);
			 System.out.println(ref);
			 spotify.getListenerDetails();
			 
			 
		 SpotifyAccount listenerFour = new SpotifyAccount();
		     listenerFour.setListenerId(104);
			 listenerFour.setListenerName("Pooja");
			 listenerFour.setEmail("pooja@gmail.com");
			 listenerFour.setCountry("UAE");
			 listenerFour.setFavoriteArtist("Shreya Ghoshal");
			 listenerFour.setSubscriptionType("Premium");
			 listenerFour.setPlaylistCount(6);
			 
			 ref = spotify.createSpotifyAccount(listenerFour);
			 System.out.println(ref);
			 spotify.getListenerDetails();
			 
			 
		 SpotifyAccount listenerFive = new SpotifyAccount();
		     listenerFive.setListenerId(105);
			 listenerFive.setListenerName("Yash");
			 listenerFive.setEmail("yash@gmail.com");
			 listenerFive.setCountry("Canada");
			 listenerFive.setFavoriteArtist("Vijay Prakash");
			 listenerFive.setSubscriptionType("Free");
			 listenerFive.setPlaylistCount(3);
			 
			 ref = spotify.createSpotifyAccount(listenerFive);
			 System.out.println(ref);
			 spotify.getListenerDetails();
	 }
}