public class Employee {

	private int id;
	private String fullName;

	public Employee(int id, String fullName) {
		this.id = id;
		this.fullName = fullName;
	}

	public Employee() {
	}

	public String getFullName() {
		return fullName;
	}

	public int getId() {
		return id;
	}

}