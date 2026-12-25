public class Game {

// instance variables
	private Team team1;
	private Team team2;
	private int possessionsPerTeam;

// constructor
	public Game(Team team1, Team team2, int possessionsPerTeam) {
	this.team1 = team1;
	this.team2 = team2;
	this.possessionsPerTeam = possessionsPerTeam;
	}

	private void simulatePossession(Team offense) {
		double shotSelection = Math.random();
		double shotRoll = Math.random();

		if (shotSelection < offense.getThreePointTendency()) {
			if (shotRoll < offense.getThreePointPercentage())
				offense.addPoints(3);
		} else {
			if (shotRoll < offense.getTwoPointPercentage()) {
				offense.addPoints(2);
			}
		}
	}

	public void simulateGame() {
		team1.resetScore();
		team2.resetScore();
		for (int i = 0; i < possessionsPerTeam; i++) {
			simulatePossession(team1);
			simulatePossession(team2);
		}
	}
	
	public Team determineWinner() {
		if (team1.getScore() > team2.getScore()) {
			return team1;
		} else if (team1.getScore() < team2.getScore()) {
			return team2;
		} else {
			return null;
		}

	}	

}