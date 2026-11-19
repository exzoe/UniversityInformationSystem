import java.util.ArrayList;
import java.util.List;

public class Faculty {

	private String name;
	private final List<Institute> institutes = new ArrayList<>();

	/**
	 * 
	 * @param institute
	 */
	public void addInstitute(Institute institute) {
		institutes.add(institute);
	}

	public int getInstituteCount() {
		return institutes.size();
	}

	/**
	 * 
	 * @param name
	 */
	public Faculty(String name) {
		this.name = name;
	}

	public String getName() {
		return name;
	}
}