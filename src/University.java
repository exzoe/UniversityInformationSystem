import java.util.ArrayList;
import java.util.List;

public class University {

	private String name;
	private final List<Faculty> faculties = new ArrayList<>();

	/**
	 * 
	 * @param faculty
	 */
	public void addFaculty(Faculty faculty) {
		faculties.add(faculty);
	}

	public int getFacultyCount() {
		return faculties.size();
	}

}