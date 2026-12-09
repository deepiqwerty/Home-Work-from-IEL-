package lesson09_Interface_Anonymuos;

public class Intro {
	
	// ---------------------------- JAVA INTERFACES ------------------------------
	// INTERFACES
	
	/* Another way to achieve abstraction in Java, is with interfaces.
	 * 
	 * An interface is a completely "abstract class" that is used to group related methods with empty bodies:
	 * 
	 * Check first the interface "Animal"
	 * To access the interface methods, the interface must be "implemented"
	 * kinda like inherited) by another class with the implements keyword (instead of extends).
	 * The body of the interface method is provided by the "implement" class:
	 * 
	 * 
	 * ****IMPORTANT****
	 * Like abstract classes, interfaces cannot be used to create objects 
	 * (in the example above, it is not possible to create an "Animal" object in the MyMainClass)
	 * Interface methods do not have a body - the body is provided by the "implement" class
	 * On implementation of an interface, you must override all of its methods
	 * Interface methods are by default abstract and public
	 * Interface attributes are by default public, static and final
	 * An interface cannot contain a constructor (as it cannot be used to create objects)
	 * 
	 * 
	 * ****Why And When To Use Interfaces?****
	 * 1) To achieve security - 
	 * hide certain details and only show the important details of an object (interface).
	 * 
	 * 2) Java does not support "multiple inheritance" (a class can only inherit from one superclass). 
	 * However, it can be achieved with interfaces, because the class can implement multiple interfaces. 
	 * Note: To implement multiple interfaces, separate them with a comma. 
	 */
	
	// ---------------------------- MULTIPLE  INTERFACES ------------------------------
	/*
	* Java does NOT support multiple inheritance with classes (a class can only 'extends' one superclass).
	* Multiple inheritance IS achieved using interfaces: one class can implement multiple interfaces.
	* Syntax: Separate interface names with a comma -> class Dog implements Animal, Pet
	* Rule: The implementing class must override ALL methods from EVERY listed interface.
	* File rule: Each 'public interface' lives in its own separate .java file (e.g., Animal.java, Pet.java).
	* Polymorphism: Different classes (Pig, Dog) can implement the same interface method (animalSound) with different outputs.
	*/
	
	
	// ---------------------------- ANONYMOUS CLASSES -----------------------------
	/*
	- Class without a name, created and instantiated at once ("on the fly") for one-time use.
	- Avoids extra .java files (no need for Cat.java or Wolf.java) and prepares  for Java Lambdas (->).
	- Examples in this project:
	  1. Interface -> Animal myCat = new Animal() { // override animalSound() & sleep() }; (Main3)
	  2. Class     -> WildAnimal myWolf = new WildAnimal() { // override makeSound() };      (Main4)
	- Rule: Ends with a semicolon (};) because it finishes the object-creation statement.
	*/
	
	// ---- PACKAGE STRUCTURE (THEORY -> SINGLE -> MULTIPLE INTERFACES) ----
	// 1. Intro.java  -> Theory notes
	// 2. Animal.java -> Interface 1: animalSound(), sleep()
	// 3. Pig.java    -> Implements Animal (single interface)
	// 4. Main1.java  -> Runs Pig
	// 5. Pet.java    -> Interface 2: play()
	// 6. Dog.java    -> Implements Animal, Pet (multiple interfaces + polymorphism)
	// 7. Main2.java  -> Runs Dog
	// 8. Main3.java      -> Anonymous class implementing Animal interface
	// 9. WildAnimal.java -> Normal class (parent for anonymous subclass)
	// 10. Main4.java     -> Anonymous class extending WildAnimal class
	
	
	

}
