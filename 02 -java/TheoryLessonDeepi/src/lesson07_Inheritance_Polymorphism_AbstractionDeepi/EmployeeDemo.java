package lesson07_Inheritance_Polymorphism_AbstractionDeepi;

// -- EmployeeDemo.java (The Abstract Parent Template)


// 1. ABSTRACT CLASS:
// Adding 'abstract' turns this class into an incomplete blueprint/template.
// Rule: You CANNOT create an object directly from an abstract class (`new EmployeeDemo()` causes an error).
// Why? In a real IT company, nobody is hired as a generic "Employee" — they are a Developer, Manager, etc.
public abstract class EmployeeDemo {

	// 2. ABSTRACT METHOD (No curly braces { }, ends with a semicolon ;):
	// Every job calculates salary differently (fixed monthly vs. hourly vs. bonus),
	// so the parent class leaves the math EMPTY.
	// Rule: Every child class that extends EmployeeDemo is FORCED to write its own calculateSalary() method.
	public abstract void calculateSalary();

	// 3. REGULAR METHOD (Normal method with a body { ... }):
	// An abstract class can still have normal methods!
	// Every worker clocks out the exact same way, so we write it once here
	// and all child classes inherit it automatically without rewriting it.
	public void clockOut() {
		System.out.println("Employee clocked out at 18:00");
	}
}
