package lesson07_Inheritance_Polymorphism_AbstractionDeepi;

public class CarDeepi extends VehicleDeepi{

		// VehicleDeepi is the SuperClass or the parent
		// CarDeepi is the SubClass or the child
	
	
	private String modelName = "Mustang";   // Car Attribute
	
	public static void main(String[] args) {
		
		
		// Create a myCar object
		CarDeepi myCar = new CarDeepi();
		
		//Call the honk() method (from the Vehicle class) on the myCar object
		myCar.honk();
		System.out.println(myCar.brand + " " + myCar.modelName);

	}

}
