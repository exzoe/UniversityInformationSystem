import java.util.ArrayList;
import java.util.List;

public class Project {

	private int id;
	private String title;
	private final List<Participation> participants = new ArrayList<>();

	public Project(int id, String title) {
		this.id = id;
		this.title = title;
	}

	public String getTitle() {
		return this.title;
	}

	public int getParticipantCount() {
		return participants.size();
	}

	/**
	 * 
	 * @param associate
	 * @param hours
	 */
	public void addParticipant(ResearchAssociate associate, int hours) {
		if (associate == null || hours <= 0) {
			throw new IllegalArgumentException("Invalid participation data");
		}

		for (Participation existing : participants) {
			if (existing.getAssociate() == associate) {
				throw new IllegalArgumentException(
						"Associate already participates in this project");
			}
		}

		Participation participation =
				new Participation(this, associate, hours);

		participants.add(participation);
		associate.addParticipation(participation);
	}

}