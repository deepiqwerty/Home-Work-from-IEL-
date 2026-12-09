package lesson07_Inheritance_Polymorphism_AbstractionDeepi;

public class IPAIntroDeepi {

	// ---------------------------- JAVA INHERITANCE ------------------------------
	
	/*In Java, it is possible to inherit attributes and methods from one class to another. 
	 *We group the "inheritance concept" into two categories:
	 * 
	 * subclass (child) - the class that inherits from another class
	 * superclass (parent) - the class being inherited from
	 * 
	 * To inherit from a class, use the "extends" keyword.
	 * 
	 * 
	 * 
	 * */
	
	
	// See the example in the class VehicleDeepi and CarDeepi 
	// In the example
	//the CarDeepi class (subclass) inherits the attributes and methods from the VehicleDeepi class (superclass):
	
	/*Why And When To Use "Inheritance"?
	 *- It is useful for code reusability: 
	 *reuse attributes and methods of an existing class when you create a new class.
	 * 
	 * The final Keyword
	 * If you don't want other classes to inherit from a class, use the final keyword:
	 * */
	
	
	
	// ---------------------------- JAVA POLYMORPHISM ------------------------------
	
	/*Polymorphism means "many forms", 
	 *and it occurs when we have many classes that are related to each other by inheritance.
	 * 
	 * Like we specified in the previous chapter; 
	 * Inheritance lets us inherit attributes and methods from another class.
	 * 
	 * Polymorphism uses those methods to perform different tasks. 
	 * This allows us to perform a single action in different ways.
	 * 
	 * For example,
	 * think of a superclass called Animal that has a method called animalSound(). 
	 * Subclasses of Animals could be Pigs, Cats, Dogs, Birds -
	 * And they also have their own implementation of an animal sound (the pig oinks, and the cat meows, etc.):
	 * 
	 * 
	 * See the example in the class Animal, Pig and Dog
	 * */
	
	//Why And When To Use "Inheritance" and "Polymorphism"?
	//It is useful for code reusability: 
	//reuse attributes and methods of an existing class when you create a new class.
	
	// The same method call gives three different results. This is polymorphism, which means "many forms".
	
	
	
	// ---------------------------- JAVA SUPER------------------------------
	/* In Java, the super keyword is used to refer to the parent class of a subclass.
	 * The most common use of the super keyword is to eliminate the confusion between 
	 * superclasses and subclasses 
	 * that have methods with the same name.
	 * 
	 * It can be used in two main ways:
	 * To access attributes and methods from the parent class
	 * To call the parent class constructor
	 * 
	 * 
	 * ACCESS PARENT METHODS
	 * If a subclass has a method with the same name as one in its parent class,
	 * you can use super to call the parent version:
	 * Note: Use super when you want to call a method from the parent class 
	 * that has been overridden in the child class.
	 * 
	 * 
	 * ACCESS PARENT ATTRIBUTES 
	 * You can also use super to access an attribute from the parent class 
	 * if they have an attribute with the same name:
	 * 
	 * 
	 * CALL PARENT CONSTRUCTOR 
	 * Use super() to call the constructor of the parent class.
	 * This is especially useful for reusing initialization code.
	  */
	
	// ---------------------------- JAVA INNER CLASSES ------------------------------
	/* In Java, it is possible to nest classes (a class within a class).
	 * The purpose of nested classes is to group classes that belong together,
	 * which makes your code more readable and maintainable.
	 *
	 * See the example in the classes OuterClass and MainInner
	 *
	 *
	 * 1. STANDARD INNER CLASS
	 * - To access the inner class, create an object of the outer class first,
	 *   and then create an object of the inner class:
	 *   OuterClass myOuter = new OuterClass();
	 *   OuterClass.InnerClass myInner = myOuter.new InnerClass();
	 *
	 *
	 * 2. PRIVATE INNER CLASS
	 * - Unlike a regular class, an inner class can be private or protected.
	 * - If you don't want outside objects to access the inner class, declare it as private:
	 *   private class InnerClass { ... }
	 * - Note: Trying to access a private inner class from an outside class (like MainInner) causes an error.
	 *
	 *
	 * 3. STATIC INNER CLASS
	 * - An inner class can be static, which means you can access it WITHOUT creating an object of the outer class:
	 *   OuterClass.InnerClass myInner = new OuterClass.InnerClass();
	 * - Note: Just like static attributes and methods, a static inner class cannot access
	 *   non-static members of the outer class.
	 *
	 *
	 * 4. ACCESS OUTER CLASS FROM INNER CLASS
	 * - One advantage of inner classes is that they can directly access attributes and methods
	 *   of the outer class (even without creating an outer object inside the inner class).
	 *
	 */
	
	// ---------------------------- JAVA ABSTRACTION ------------------------------
		/* Data abstraction hides certain details and shows only essential information to the user.
		 * Abstraction is achieved with either abstract classes or interfaces.
		 *
		 * See the example in the classes EmployeeDemo, DeveloperDemo, and CompanyAbstractionDemo
		 *
		 * 1. ABSTRACT CLASS (`public abstract class EmployeeDemo`):
		 * - A restricted parent class that CANNOT be used to create objects directly.
		 *   Example: `new EmployeeDemo()` causes a compile error.
		 * - To use it, another class must inherit from it using `extends`.
		 *
		 * 2. ABSTRACT METHOD (`public abstract void calculateSalary();`):
		 * - Can ONLY exist inside an abstract class.
		 * - Has NO body `{ ... }` — it ends with a semicolon `;`.
		 * - Forces every child subclass to `@Override` and write its own version of the method.
		 *
		 * 3. REGULAR METHODS IN ABSTRACT CLASSES (`public void clockOut()`):
		 * - An abstract class can contain both abstract methods (no body) and regular methods (with a body).
		 * - Child classes inherit regular methods normally.
		 *
		 * Why Use Abstraction?
		 * - To enforce rules across subclasses (guaranteeing every Employee type has calculateSalary())
		 *   while sharing common code (like clockOut()) in one parent class.
		 */
	
	
	
	// ---------------------------- SUMMARY -----------------------------------------
	/*
	- Encapsulation: keep data private, and change it only through public methods. 
	- Inheritance: a child class gets the attributes and methods of its parent class. 
	- Polymorphism: the same method call does different things, depending on the object. 
	- Abstraction: hide the details, and show only what is important. 
	*/
	
}
