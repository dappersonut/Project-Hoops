public class MonteCarlo {


	public static void main(String[] args) {

		//Simulation settings
		int gamesSimulated = 10000;

		//Counters
		int team1Wins = 0;
		int team2Wins = 0;
		int tieGames = 0;
		int team1Points = 0;
		int team2Points = 0;

		Team heat = TeamFactory.createHeat();
		Team celtics = TeamFactory.createCeltics();
		Game monteCarGame = new Game(heat, celtics, 100);

		//Simulation Loop
		for (int i = 0; i < gamesSimulated; i++) {
			monteCarGame.simulateGame();
			team1Points += heat.getScore();
			team2Points += celtics.getScore();

			Team winner = monteCarGame.determineWinner();
			if (winner == null) {
				tieGames++;
			} else if (winner == heat){
				team1Wins++;
			} else {
				team2Wins++;
			}
		}
		
		/*Games Simulated Check
		System.out.println(team1Wins + team2Wins + tieGames);*/

		//Calculate Statistics
		double team1PPG = (double) team1Points / gamesSimulated;
		double team2PPG = (double) team2Points / gamesSimulated;
		double team1WinPercentage = ( (double) team1Wins / gamesSimulated) * 100;
		double team2WinPercentage = ( (double) team2Wins / gamesSimulated) * 100;
		double pointDifferential = team1PPG - team2PPG;

		//Print Statistics
		System.out.println("========== MONTE CARLO SIMULATION ==========");
		System.out.printf("%nGames Simulated: %,d%n%n", gamesSimulated);
		System.out.printf("%-12s %8s %9s %8s%n", "Team", "Wins", "Win%", "PPG");
		System.out.printf("%-12s %8d %8.2f%% %8.2f%n",
							heat.getTeamName(), team1Wins,
							team1WinPercentage, team1PPG);
		System.out.printf("%-12s %8d %8.2f%% %8.2f%n",
							celtics.getTeamName(), team2Wins,
							team2WinPercentage, team2PPG);
		System.out.printf("Point Differential: %+.2f%n", pointDifferential);
		System.out.println("Tie Games: " + tieGames);


	}
}