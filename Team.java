public class Team {

	private String teamName;
	private int score;
	private double threePointTendency;
	private double twoPointPercentage;
	private double threePointPercentage;

	public Team(String teamName, double twoPointPercentage, 
				double threePointPercentage, double threePointTendency) {
		this.teamName = teamName;
		this.score = 0;
		this.twoPointPercentage = twoPointPercentage;
		this.threePointPercentage = threePointPercentage;
		this.threePointTendency = threePointTendency;
	}

	// getters
	public String getTeamName() {
		return teamName;
	}

	public int getScore() {
		return score;
	}

	public double getTwoPointPercentage() {
		return twoPointPercentage;
	}

	public double getThreePointPercentage() {
		return threePointPercentage;
	}

	public double getThreePointTendency(){
		return threePointTendency;
	}

	// updaters

	public void addPoints(int points) {
		score += points;
	}

	public void resetScore() {
		score = 0;
	}
} 