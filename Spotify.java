class Spotify{
   SpotifyAccount spotifyAccount ;
   
   public boolean createSpotifyAccount(SpotifyAccount spotifyAccount){
   boolean isAccountCreated = false;
		
		boolean isListenerIdValid = false;
		boolean isListenerNameValid = false;
		boolean isEmailValid = false;
		boolean isCountryValid = false;
		boolean isFavoriteArtistValid = false;
		boolean isSubscriptionTypeValid = false;
		boolean isPlaylistCountValid = false;
		
		int lId = spotifyAccount.getListenerId();
		if(lId > 0){
		    isListenerIdValid = true ;
		}else{
			System.out.println("Listener Id not valid");
		}
		
		String lName = spotifyAccount.getListenerName();
		if(lName != null && !lName.isEmpty()){
			isListenerNameValid = true;
		}else{
			System.out.println("Listener Name not valid");
		}
		
		String emailId = spotifyAccount.getEmail();
		if(emailId != null && !emailId.isEmpty()){
			isEmailValid = true;
		}else{
			System.out.println("Email not valid");
		}
		
		String country = spotifyAccount.getCountry();
		if(country != null && !country.isEmpty()){
			isCountryValid = true;
		}else{
			System.out.println("Country not valid");
		}
		
		String artist = spotifyAccount.getFavoriteArtist();
		if(artist != null && !artist.isEmpty()){
			isFavoriteArtistValid = true;
		}else{
			System.out.println("Favorite Artist not valid");
		}
		
		String subscription = spotifyAccount.getSubscriptionType();
		if(subscription != null && !subscription.isEmpty()){
			isSubscriptionTypeValid = true;
		}else{
			System.out.println("Subscription Type not valid");
		}
		
		int playlist = spotifyAccount.getPlaylistCount();
		if(playlist >= 0){
			isPlaylistCountValid = true;
		}else{
			System.out.println("Playlist Count not valid");
		}
		
		if(isListenerIdValid == true && isListenerNameValid == true && isEmailValid == true &&
		   isCountryValid == true && isFavoriteArtistValid == true &&
		   isSubscriptionTypeValid == true && isPlaylistCountValid == true){
			this.spotifyAccount = spotifyAccount;
			isAccountCreated = true;
		}
		return isAccountCreated;
	
   }
	
	public  void getListenerDetails(){
		System.out.println("Fetching Spotify Listener Details...........");
		System.out.println("Listener Id is : "+spotifyAccount.getListenerId());
		System.out.println("Listener Name is : "+spotifyAccount.getListenerName());
		System.out.println("Email Id is : "+spotifyAccount.getEmail());
		System.out.println("Country : "+spotifyAccount.getCountry());
		System.out.println("Favorite Artist : "+spotifyAccount.getFavoriteArtist());
		System.out.println("Subscription Type : "+spotifyAccount.getSubscriptionType());
		System.out.println("Playlist Count : "+spotifyAccount.getPlaylistCount());
	}
}