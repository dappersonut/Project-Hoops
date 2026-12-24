public class ProjectHoops {
	
	public static void main(String[] args) {

		Team heat = new Team("Heat", 0.48);
		Team celtics = new Team("Celtics", 0.51);

		Game game1 = new Game(heat, celtics, 100);
		game1.simulateGame();

		System.out.println(heat.getTeamName() + ": " + heat.getScore());
		System.out.println(celtics.getTeamName() + ": " + celtics.getScore());

		

		Team winner = game1.determineWinner();
		if (winner == null) {
			System.out.println("It's a tie!");
		} else {
		System.out.println(winner.getTeamName() + " wins!");
		}
	
	}
}