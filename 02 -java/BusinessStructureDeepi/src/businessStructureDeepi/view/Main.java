package businessStructureDeepi.view;

import businessStructureDeepi.controller.LVMHGroupCtrl;
import businessStructureDeepi.model.Employee;
import businessStructureDeepi.model.LVMHGroup;
import businessStructureDeepi.model.EmployeeCreator;

public class Main {

    public static void main(String[] args) {
    	
        // Create the model and controller
        LVMHGroup lvmh = new LVMHGroup("LVMH Group");
        LVMHGroupCtrl ctrl = new LVMHGroupCtrl(lvmh);

        // Load employees from db.csv
        ctrl.loadEmployeesFromCSV("./db.csv");

        // Manually add one more employee using EmployeeCreator
        Employee newHire = EmployeeCreator.createEmployee("EXTERNAL CONSULTANT", "Marco Polo", 0.0, "New Hire", 1200.0);
        lvmh.addEmployee(newHire);

        // Print the full company report
        System.out.println(ctrl.getCompanyReport());

        // Search for an employee by ID
        Employee found = ctrl.findEmployeeById(1);
        System.out.println("Found employee: " + found);

        // Save updated list back to a CSV file
        ctrl.saveEmployeesToCSV("updated_db.csv");
    }
}