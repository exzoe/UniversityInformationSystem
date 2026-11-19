public class Course {

	private int id;
	private String title;
	private Lecturer lecturer;

	public Course(int id, String title) {
		this.id = id;
		this.title = title;
	}

	public String getTitle() {
		return this.title;
	}

	public Lecturer getLecturer() {
		return this.lecturer;
	}

	/**
	 *
	 * @param lecturer
	 */
	public void assignLecturer(Lecturer lecturer) {
		if (lecturer == null) {
			throw new IllegalArgumentException("Lecturer cannot be null");
		}

		if (this.lecturer == lecturer) {
			return;
		}

		if (this.lecturer != null) {
			this.lecturer.removeCourse(this);
		}

		this.lecturer = lecturer;
		lecturer.addCourse(this);
	}

}