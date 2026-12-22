public class ProjectHoops {
	
	public static void main(String[] args) {

		Team heat = new Team("Heat", 0.48);
		Team celtics = new Team("Celtics", 0.51);

		heat.addPoints(2);
		celtics.addPoints(2);
		heat.addPoints(2);

		System.out.println(heat.getTeamName() + ": " + heat.getScore());
		System.out.println(celtics.getTeamName() + ": " + celtics.getScore());

	}
}