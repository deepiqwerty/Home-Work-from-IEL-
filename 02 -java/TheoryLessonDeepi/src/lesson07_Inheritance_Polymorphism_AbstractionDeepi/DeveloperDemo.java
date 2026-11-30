package lesson07_Inheritance_Polymorphism_AbstractionDeepi;

// 4. SUBCLASS (Child):
// DeveloperDemo is a normal (concrete) class that inherits from EmployeeDemo using 'extends'.
// Because it extends an abstract class, Java forces it to fill in ALL abstract methods from EmployeeDemo.
public class DeveloperDemo extends EmployeeDemo {

	// 5. IMPLEMENTING THE ABSTRACT METHOD:
	// Here DeveloperDemo provides the missing body { ... } for calculateSalary().
	// If you delete this method, Eclipse/Java will show a red compile error!
	@Override
	public void calculateSalary() {
		System.out.println("Developer salary: €2,500");
	}

	// Note: We do NOT need to write clockOut() here — DeveloperDemo already inherited it from EmployeeDemo!
}
