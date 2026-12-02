package businessStructureDeepi.model;

// Abstract parent class - "Employee"
public abstract class Employee {

	// Shared fields across all inherited subclasses 
	// Mandatory info that is going to be in the shared class
	private int id;
	private String name;
	private double baseSalary;
	private static int nextId = 1; // MUST be static so it's shared across all employees!
	
	// Constructor shared data when a child subclass calls super(...)
	// To create an employee, this is the mandatory info I need to give
	public Employee(String name, double baseSalary ) {
	    this.name = name;
	    this.baseSalary = baseSalary;
	    this.id = nextId++;
	}

	// Abstract methods (no body): every child subclass MUST implement these
	// Requested methods by Dario
	public abstract double calculateSalary(); // Method to calculate salary
	public abstract String toCSV();           // Method to interact with CSV

	// Getters & Setters for shared fields as they are private
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getBaseSalary() {
		return baseSalary;
	}

	public void setBaseSalary(double baseSalary) {
		this.baseSalary = baseSalary;
	}

	// Default readable text output when printing an Employee object
	@Override
	public String toString() {
		return "Employee " + name;
	}
}

