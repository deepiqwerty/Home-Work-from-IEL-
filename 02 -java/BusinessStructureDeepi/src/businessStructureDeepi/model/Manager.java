package businessStructureDeepi.model;

// Manager inherits all fields and methods from the Employee base class
public class Manager extends Employee {
	
	// Specific attributes only a Manager has
	private String managerType;
	private double bonusSalary;

	// Constructor: creates a Manager object
	public Manager(String name, double baseSalary, String managerType, double bonusSalary) {
		super(name, baseSalary); // Sends shared fields up to the Employee constructor
		this.managerType = managerType; // Saves the manager's department/role
		this.bonusSalary = bonusSalary; // Saves the manager's extra bonus
	}

	// Calculates total pay by adding the base salary (from Employee) and the bonus
	@Override
	public double calculateSalary() {
		return getBaseSalary() + getbonusSalary();
	}

	// Converts all Manager data into a single comma-separated line for saving to a CSV file
	@Override
	public String toCSV() {
		return "MANAGER," + this.getId() + "," + this.getName() + "," + this.getBaseSalary() + "," + this.managerType + "," + this.bonusSalary;
	}

	// Getter and Setter for managerType (lets other classes read or change it safely)
	public String getManagerType() {
		return managerType;
	}

	public void setManagerType(String managerType) {
		this.managerType = managerType;
	}

	// Getter and Setter for bonusSalary (lets other classes read or change it safely)
	public double getbonusSalary() {
		return bonusSalary;
	}

	public void setbonusSalary(double bonusSalary) {
		this.bonusSalary = bonusSalary;
	}
	
	// Returns a readable text description when printing a Manager object
	@Override
	public String toString() {
		return "Employee " + getName() + " is a " + managerType + " manager";
	}
}
