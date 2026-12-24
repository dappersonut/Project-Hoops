public class GameTest {

	public static void testGame(double fgTeam1, double fgTeam2,
                            int possessions, int expectedScore1,
                            int expectedScore2) {
		Team team1 = new Team("Team 1", fgTeam1);
		Team team2 = new Team("Team 2", fgTeam2);
		Game gametest = new Game(team1, team2, possessions);

		gametest.simulateGame();

		if (team1.getScore() == expectedScore1 && 
			team2.getScore() == expectedScore2) {
			System.out.println("PASS");
		} else {
			System.out.println("FAIL");
			System.out.println("Expected: " + expectedScore1 + " - " + expectedScore2);
			System.out.println("Actual: " + team1.getScore() + " - " + team2.getScore());
			System.out.println();
		}
	}

	public static void main(String[] args) {
		testGame(1.0, 0.0, 100, 200, 0);
		testGame(0.0, 1.0, 75, 0, 150);
		testGame(1.0, 1.0, 0, 0, 0);
	}
}