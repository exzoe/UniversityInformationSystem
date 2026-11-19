import java.util.ArrayList;
import java.util.List;

public class ResearchAssociate extends Employee {
	private final List<Participation> participations = new ArrayList<>();

	public ResearchAssociate(int id, String fullName) {
		super(id, fullName);
	}

	public void viewParticipatingProjects() {
		System.out.println("Projects for " + getFullName() + ":");

		if (participations.isEmpty()) {
			System.out.println("No participating projects");
			return;
		}

		for (Participation participation : participations) {
			System.out.println("- "
					+ participation.getProject().getTitle()
					+ " (" + participation.getHours() + " hours)");
		}
	}

	public void addParticipation(Participation participation) {
		if (participation == null || participation.getAssociate() != this) {
			throw new IllegalArgumentException("Invalid participation");
		}

		if (!participations.contains(participation)) {
			participations.add(participation);
		}
	}

}