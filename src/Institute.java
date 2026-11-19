import java.util.ArrayList;
import java.util.List;

public class Institute {

	private String name;
	private String address;
	private final List<Employee> employees = new ArrayList<>();

	public Institute(String name, String address) {
		this.name = name;
		this.address = address;
	}

	public String getName() {
		return name;
	}

	public void addEmployee(Employee employee) {
		employees.add(employee);
	}

	public int getEmployeeCount() {
		return employees.size();
	}
}