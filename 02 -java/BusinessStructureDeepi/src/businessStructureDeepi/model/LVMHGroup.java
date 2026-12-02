package businessStructureDeepi.model;

import java.util.ArrayList;
import java.util.List;

//Holds the company's name and its list of employees.
public class LVMHGroup {

	// Private fields for companyName (String) and employees (List of Employee)
	private String companyName;
	private List<Employee> employees;

	// Creates the company with its name and starts with an empty employee list
	// so employees can be added safely via addEmployee()
	public LVMHGroup(String companyName) {
		this.companyName = companyName;
		this.employees = new ArrayList<>();
	}

	// Getter and setter for companyName
	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	// Getter for the employees list
	public List<Employee> getEmployees() {
		return employees;
	}

	// Adds a valid "non-null" employee to the list
	public void addEmployee(Employee employee) {
		if (employee != null) {
			this.employees.add(employee);
		}
	}
	
	//Search an employee from the list
	public boolean searchEmployee(Employee employee) {
		return this.employees.contains(employee);
	}

	// Removes an employee from the list
	public void removeEmployee(Employee employee) {
		this.employees.remove(employee);
	}
}