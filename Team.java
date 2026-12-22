public class Team {

	private String teamName;
	private int score;
	private double fgPercentage;

	public Team(String teamName, double fgPercentage) {
		this.teamName = teamName;
		this.score = 0;
		this.fgPercentage = fgPercentage;
	}

	// getters
	public String getTeamName() {
		return teamName;
	}

	public int getScore() {
		return score;
	}

	public double getFgPercentage() {
		return fgPercentage;
	}

	// updaters

	public void addPoints(int points) {
		score += points;
	}
} 