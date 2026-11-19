import java.util.ArrayList;
import java.util.List;

public class UniversityService {

	private University university;
	private final List<Employee> registeredEmployees = new ArrayList<>();
	private final List<Course> courses = new ArrayList<>();
	private final List<Project> projects = new ArrayList<>();
	private int nextCourseId = 1;
	private int nextProjectId = 1;

	public UniversityService(University university) {
		this.university = university;
	}

	private void addRegisteredEmployee(Employee employee) {
		if (employee.getId() <= 0
				|| employee.getFullName() == null
				|| employee.getFullName().isBlank()) {
			throw new IllegalArgumentException("Invalid employee data");
		}

		for (Employee existing : registeredEmployees) {
			if (existing.getId() == employee.getId()) {
				throw new IllegalArgumentException("Employee ID already exists");
			}
		}

		registeredEmployees.add(employee);
	}

	/**
	 * 
	 * @param id
	 * @param fullName
	 */
	public Employee registerEmployee(int id, String fullName) {
		Employee employee = new Employee(id, fullName);
		addRegisteredEmployee(employee);
		return employee;
	}

	public Lecturer registerLecturer(int id, String fullName) {
		Lecturer lecturer = new Lecturer(id, fullName);
		addRegisteredEmployee(lecturer);
		return lecturer;
	}

	public ResearchAssociate registerResearchAssociate(
			int id, String fullName) {

		ResearchAssociate associate =
				new ResearchAssociate(id, fullName);

		addRegisteredEmployee(associate);
		return associate;
	}

	/**
	 * 
	 * @param name
	 */
	public Faculty createFaculty(String name) {
		if (name == null || name.isBlank()) {
			throw new IllegalArgumentException("Faculty name cannot be empty");
		}

		Faculty faculty = new Faculty(name.trim());
		university.addFaculty(faculty);

		return faculty;
	}

	/**
	 * 
	 * @param faculty
	 * @param name
	 * @param address
	 */
	public Institute createInstitute(Faculty faculty, String name, String address) {

		if (faculty == null) {
			throw new IllegalArgumentException("Faculty is required");
		}

		if (name == null || name.isBlank()) {
			throw new IllegalArgumentException("Institute name cannot be empty");
		}

		Institute institute = new Institute(name.trim(), address);
		faculty.addInstitute(institute);

		return institute;
	}

	/**
	 * 
	 * @param employee
	 * @param institute
	 */
	public void assignEmployeeToInstitute(Employee employee, Institute institute) {

		if (employee == null || institute == null) {
			throw new IllegalArgumentException("Employee and institute are required");
		}

		institute.addEmployee(employee);
	}

	/**
	 * 
	 * @param title
	 */
	public Course createCourse(String title) {
		if (title == null || title.isBlank()) {
			throw new IllegalArgumentException("Course title cannot be empty");
		}

		Course course = new Course(nextCourseId++, title.trim());
		courses.add(course);

		return course;
	}

	/**
	 * 
	 * @param title
	 */
	public Project createProject(String title) {
		if (title == null || title.isBlank()) {
			throw new IllegalArgumentException("Project title cannot be empty");
		}

		Project project = new Project(nextProjectId++, title.trim());
		projects.add(project);

		return project;
	}

	/**
	 * 
	 * @param lecturer
	 * @param course
	 */
	public void assignLecturerToCourse(Lecturer lecturer, Course course) {
		if (lecturer == null || course == null) {
			throw new IllegalArgumentException("Lecturer and course are required");
		}

		course.assignLecturer(lecturer);
	}

	/**
	 * 
	 * @param associate
	 * @param project
	 * @param hours
	 */
	public void assignResearchAssociateToProject(ResearchAssociate associate, Project project, int hours) {

		if (associate == null || project == null) {
			throw new IllegalArgumentException("Associate and project are required");
		}

		project.addParticipant(associate, hours);
	}

	public int getRegisteredEmployeeCount() {
		return registeredEmployees.size();
	}

	public int getCourseCount() {
		return courses.size();
	}

	public int getProjectCount() {
		return projects.size();
	}

}