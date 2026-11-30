package businessStructureDeepi.model;

// Inherits shared fields (id, name, baseSalary) and methods from the abstract Employee class
public class Developer extends Employee {

	// Specific field for Developer (e.g., "Frontend", "Backend", "Fullstack")
	// Stores specialization info unique to developers that isn't in Employee
	private String developerType;

	// Constructor: passes shared data up to Employee via super() and requires developerType
	public Developer(String name, double baseSalary, String developerType) {
		super(name, baseSalary);
		this.developerType = developerType;
	}

	// Mandatory implementation of Employee's abstract calculateSalary() method
	// Must be overridden because Employee defines it without a body
	@Override
	public double calculateSalary() {
		return getBaseSalary();
	}

	// Converts this Developer into a comma-separated text line to save in the CSV file
	// In Employee: Developer cannot touch them directly (this.name), so it must use Employee's getters (getName()).
	
	@Override
	public String toCSV() {
		return "DEVELOPER," + this.getId() + "," + this.getName() + "," + this.getBaseSalary() + "," + this.developerType;
	}

	// Getter & Setter for developerType
	public String getDeveloperType() {
		return developerType;
	}

	public void setDeveloperType(String developerType) {
		this.developerType = developerType;
	}

	// Returns a readable text summary when printing the object to the console
	@Override
	public String toString() {
		return "Employee " + getName() + " is a " + developerType + " developer";
	}
}
