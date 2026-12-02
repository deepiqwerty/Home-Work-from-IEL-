package businessStructureDeepi.controller;

import businessStructureDeepi.model.Employee;
import businessStructureDeepi.model.LVMHGroup;
import businessStructureDeepi.model.EmployeeCreator;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

// Controller class manages employee operations, CSV reading/writing, and formatted reports
public class LVMHGroupCtrl {

	//Connects the Controller to the Model (LVMHGroup)
    private LVMHGroup company;

    //Constructors
    public LVMHGroupCtrl(LVMHGroup company) {
        this.company = company;
    }

    // Reads employees from a CSV file, creates objects using EmployeeCreator, and adds them to LVMHGroup
    // We use this Method to load employees
    public void loadEmployeesFromCSV(String filePath) {
        File csvFile = new File(filePath);  // Point to the CSV file location on disk

        // Try & Catch safely attempt to open and read the file, catching an error if the file does not exist 
        try {
            Scanner fileReader = new Scanner(csvFile); // Open the file to read it line by line

            while (fileReader.hasNextLine()) { // Loop through every row until the end of the file
                String line = fileReader.nextLine();
                if (line.trim().isEmpty()) {
                    continue;
                }

                // Split the columns by comma and trim extra spaces
                String[] columns = line.split(",");
                String position = columns[0].trim();
                //int id = Integer.parseInt(columns[1].trim()); // Commented out because ID is auto-incremented
                String name = columns[2].trim();

                // Default placeholder for specific columns
                double baseSalary = 0.0;
                String extraText = "";
                double extraAmount = 0.0;

                // Developers have 5 columns (no extraAmount), while other roles have 6
                // so we run a check 
                if (position.equalsIgnoreCase("DEVELOPER")) {
                    baseSalary = Double.parseDouble(columns[3].trim());
                    extraText = columns[4].trim();
                } else if (position.equalsIgnoreCase("MANAGER")
                        || position.equalsIgnoreCase("VAT CONSULTANT")
                        || position.equalsIgnoreCase("EXTERNAL CONSULTANT")) {
                    baseSalary = Double.parseDouble(columns[3].trim());
                    extraText = columns[4].trim();
                    extraAmount = Double.parseDouble(columns[5].trim());
                }

             // Create the right Employee object from the csv data and add it to the "company"
                Employee loadedEmployee = EmployeeCreator.createEmployee(position, name, baseSalary, extraText, extraAmount);
                company.addEmployee(loadedEmployee);
            }

            fileReader.close();
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + filePath);
        }
    }

    // Saves all current employees to a CSV file using each subclass's toCSV() method
    public void saveEmployeesToCSV(String filePath) {
    	// Safely open the file for writing and catch permission errors
        try {
            FileWriter csvWriter = new FileWriter(filePath);
            
            // Convert each employee into a CSV row and write it on a new line 
            for (Employee loadedEmployee : company.getEmployees()) {
            	csvWriter.write(loadedEmployee.toCSV() + "\n");
            }

            csvWriter.close(); // Close the file so changes are actually saved
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    // Search for an employee by ID using a standard for-each loop
    public Employee findEmployeeById(int id) {
        for (Employee loadedEmployee : company.getEmployees()) {
            if (loadedEmployee.getId() == id) {
                return loadedEmployee;
            }
        }
        return null;
    }

    // Removes an employee by ID
    public boolean removeEmployeeById(int id) {
        Employee found = findEmployeeById(id);
        if (found != null) {
            company.removeEmployee(found);
            return true;
        }
        return false;
    }

    // Calculates total payroll across all employees
    public double calculateTotalPayroll() {
        double total = 0.0;
        for (Employee loadedEmployee : company.getEmployees()) {
            total += loadedEmployee.calculateSalary();
        }
        return total;
    }

    // Builds a formatted text list of all employees using "StringBuilder"
    // What is StringBuilder
    public String getCompanyReport() {
    	
    	//Create an empty notepad so we can build the report line by line without wasting memory.
    	//Meaning of wasting memory - Avoids creating and throwing away a new String copy on every loop iteration
        StringBuilder staffSummary = new StringBuilder();
        staffSummary.append("** ").append(company.getCompanyName()).append(" Staff **\n");

        // Loop through all employees and add each person's info on a new line
        for (Employee loadedEmployee : company.getEmployees()) {
        	staffSummary.append(loadedEmployee.toString()).append("\n");
        }

        // Add the final payroll total and hand back the completed report as text
        staffSummary.append("Total Payroll: ").append(calculateTotalPayroll()).append("\n");
        return staffSummary.toString();
    }
}