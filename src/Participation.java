public class Participation {

	private int hours;
	private Project project;
	private ResearchAssociate associate;

	public Participation(Project project, ResearchAssociate associate, int hours) {
		this.project = project;
		this.associate = associate;
		this.hours = hours;
	}

	public Project getProject() {
		return this.project;
	}

	public ResearchAssociate getAssociate() {
		return this.associate;
	}

	public int getHours() {
		return this.hours;
	}

}