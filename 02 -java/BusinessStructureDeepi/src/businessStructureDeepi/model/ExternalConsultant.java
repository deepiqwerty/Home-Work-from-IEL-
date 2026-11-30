package businessStructureDeepi.model;

// An external contractor who works by project/contract fee
public class ExternalConsultant extends Employee {

	// Specific attributes only an ExternalConsultant has
	private String contractType;
	private double fee;

	// Constructor: We have to  passes 0.0 as baseSalary cannot be given to the contractor as he is paid by flat fee)
	public ExternalConsultant(String name, double baseSalary, String contractType, double fee) {
		super(name, 0.0);
		this.contractType = contractType;
		this.fee = fee;
	}

	// Calculates total pay: returns the flat consulting fee directly (no base salary)
	@Override
	public double calculateSalary() {
		return this.fee;
	}

	// Formats the consultant's data as a single CSV line, keeping id, name, and baseSalary in columns 1-3
	@Override
	public String toCSV() {
		return "EXTERNAL CONSULTANT," + this.getId() + "," + this.getName() + "," + this.getBaseSalary() + "," + this.contractType + "," + this.fee;
	}

	// Getters and setters for ExternalConsultant-specific fields
	public String getContractType() {
		return contractType;
	}

	public void setContractType(String contractType) {
		this.contractType = contractType;
	}

	public double getFee() {
		return fee;
	}

	public void setFee(double fee) {
		this.fee = fee;
	}

	// Returns a readable text description of the external consultant
	@Override
	public String toString() {
		return "Employee " + getName() + " is a " + contractType + " contractor";
	}

}
