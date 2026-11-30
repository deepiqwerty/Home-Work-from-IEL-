package lesson07_Inheritance_Polymorphism_AbstractionDeepi;

public class CompanyAbstractionDemo {

	public static void main(String[] args) {
		// ❌ THIS FAILS (Compile Error):
		// EmployeeDemo emp = new EmployeeDemo();
		// Why? Because EmployeeDemo is 'abstract' — it is an incomplete template, not a real object.

		// ✅ THIS WORKS:
		// We create a concrete child object (DeveloperDemo):
		DeveloperDemo myDev = new DeveloperDemo();

		// Calls the method implemented inside DeveloperDemo:
		myDev.calculateSalary(); // Output: Developer salary: €2,500

		// Calls the regular method inherited from EmployeeDemo:
		myDev.clockOut();        // Output: Employee clocked out at 18:00

		// 💡 BONUS (Polymorphism + Abstraction together — how your homework will work!):
		// You can still use the abstract parent as the variable type on the left:
		EmployeeDemo polymorphicDev = new DeveloperDemo();
		polymorphicDev.calculateSalary(); // Output: Developer salary: €2,500
	}
}
