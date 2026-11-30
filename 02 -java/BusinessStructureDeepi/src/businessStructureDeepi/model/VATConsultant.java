package businessStructureDeepi.model;

// A freelance consultant who invoices with a VAT number (Partita IVA IN Italian )
public class VATConsultant extends Employee {
	
	// Specific attributes only a VATConsultant has
	private String vatNumber;
	private double netFee;
	
	// Constructor: passes 0.0 as baseSalary to Employee (paid via net fee + VAT, not base salary)
	public VATConsultant(String name, double baseSalary, String vatNumber, double netFee) {
		super(name, 0.0);
		this.vatNumber = vatNumber;
		this.netFee = netFee;
	}

	// Calculates total invoice pay including 22% Italian VAT (IVA)
	@Override
	public double calculateSalary() {
		return this.netFee * 1.22;
	}

	// Formats the VAT consultant's data as a CSV line with a distinct role tag for file loading
	@Override
	public String toCSV() {
		return "VAT CONSULTANT," + this.getId() + "," + this.getName() + "," + this.getBaseSalary() + "," + this.vatNumber + "," + this.netFee;
	}

	// Getters and setters for VATConsultant-specific fields
	public String getVatNumber() {
		return vatNumber;
	}

	public void setVatNumber(String vatNumber) {
		this.vatNumber = vatNumber;
	}

	public double getNetFee() {
		return netFee;
	}

	public void setNetFee(double netFee) {
		this.netFee = netFee;
	}
	
	// Returns a readable text summary of the VAT consultant
	@Override
	public String toString() {
		return "VAT Consultant: " + getName() + " - VAT Number: " + vatNumber;
	}
}
