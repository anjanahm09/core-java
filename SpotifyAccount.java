public class SpotifyAccount{ 
 
	private int lId ;
	private String lName ;
	private String emailId ;
	private String country ;
	private String favoriteArtist ;
	private String subscriptionType ;
	private int playlistCount ;
	
	
	public void setListenerId(int lId){
		this.lId = lId;
	}
	public int getListenerId(){
		return this.lId;
	}
	
	public void setListenerName(String lName){
		this.lName = lName;
	}
	public String getListenerName(){
		return this.lName;
	}
	
	public void setEmail(String emailId){
		this.emailId = emailId;
	}
	public String getEmail(){
		return this.emailId;
	}
	
	public void setCountry(String country){
		this.country = country;
	}
	public String getCountry(){
		return this.country;
	}
	
	public void setFavoriteArtist(String favoriteArtist){
		this.favoriteArtist = favoriteArtist;
	}
	public String getFavoriteArtist(){
		return this.favoriteArtist;
	}
	
	public void setSubscriptionType(String subscriptionType){
		this.subscriptionType = subscriptionType;
	}
	public String getSubscriptionType(){
		return this.subscriptionType;
	}
	
	public void setPlaylistCount(int playlistCount){
		this.playlistCount = playlistCount;
	}
	public int getPlaylistCount(){
		return this.playlistCount;
	}
}