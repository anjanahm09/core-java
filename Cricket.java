class Cricket{

	String teamName;
	String captain;
	String coach;
	int players;
	String format;
	String stadium;
	String country;
	int overs;
	String ballType;
	String batBrand;
	boolean dayMatch;
	boolean nightMatch;
	int wickets;
	int runs;
	int boundaries;
	int sixes;
	String sponsor;
	String jerseyColor;
	int ranking;
	String board;

	Cricket(){
		System.out.println("Cricket created using default constructor");
	}

	Cricket(String teamName,String captain,String coach,int players,String format,String stadium,String country,int overs,String ballType,String batBrand,boolean dayMatch,boolean nightMatch,int wickets,int runs,int boundaries,int sixes,String sponsor,String jerseyColor,int ranking,String board){

		this.teamName=teamName;
		this.captain=captain;
		this.coach=coach;
		this.players=players;
		this.format=format;
		this.stadium=stadium;
		this.country=country;
		this.overs=overs;
		this.ballType=ballType;
		this.batBrand=batBrand;
		this.dayMatch=dayMatch;
		this.nightMatch=nightMatch;
		this.wickets=wickets;
		this.runs=runs;
		this.boundaries=boundaries;
		this.sixes=sixes;
		this.sponsor=sponsor;
		this.jerseyColor=jerseyColor;
		this.ranking=ranking;
		this.board=board;
	}
}
