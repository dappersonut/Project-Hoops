public class TeamFactory {

	public static Team createHeat() {
		return new Team("Heat", 0.55, 0.36, 0.40);
	}

	public static Team createCeltics() {
		return new Team("Celtics", 0.57, 0.39, 0.48);
	}
}