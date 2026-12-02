package businessStructureDeepi.model;

// To create object from the blue print of class Employee 
public class EmployeeCreator {

	// extraText and extraAmount store the extra fields each role needs,
	// because not all subclasses share the same attributes
    public static Employee createEmployee(String position, String name, double baseSalary, String extraText, double extraAmount) {
        if (position == null) {
            return null;
        }

  
        // .trim(), clean any extra spaces from the "position" string
        String removeSpace = position.trim();

        // The below reads the position text and creates the matching concrete Employee subclass 
        //(since Employee is abstract)
        
        if (removeSpace.equalsIgnoreCase("DEVELOPER")) {
            return new Developer(name, baseSalary, extraText);

        } else if (removeSpace.equalsIgnoreCase("MANAGER")) {
            return new Manager(name, baseSalary, extraText, extraAmount);

        } else if (removeSpace.equalsIgnoreCase("EXTERNAL CONSULTANT")) {
            return new ExternalConsultant(name, extraText, extraAmount);

        } else if (removeSpace.equalsIgnoreCase("VAT CONSULTANT")) {
            return new VATConsultant(name, baseSalary, extraText, extraAmount);

        } else {
            System.out.println("Unknown position: " + position);
            return null;
        }
    }
}
