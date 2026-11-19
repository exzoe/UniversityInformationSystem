import java.util.ArrayList;
import java.util.List;

public class Lecturer extends ResearchAssociate {
	private final List<Course> assignedCourses = new ArrayList<>();

	public Lecturer(int id, String fullName) {
		super(id, fullName);
	}

	public void viewAssignedCourses() {
		System.out.println("Courses for " + getFullName() + ":");

		if (assignedCourses.isEmpty()) {
			System.out.println("No assigned courses");
			return;
		}

		for (Course course : assignedCourses) {
			System.out.println("- " + course.getTitle());
		}
	}

	void addCourse(Course course) {
		if (!assignedCourses.contains(course)) {
			assignedCourses.add(course);
		}
	}

	void removeCourse(Course course) {
		assignedCourses.remove(course);
	}

}