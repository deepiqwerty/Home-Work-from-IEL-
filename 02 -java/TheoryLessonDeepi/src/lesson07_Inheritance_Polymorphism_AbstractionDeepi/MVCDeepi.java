package lesson07_Inheritance_Polymorphism_AbstractionDeepi;

public class MVCDeepi {

	// ---------------------------- JAVA MVC PATTERN ------------------------------
	/* Model-View-Controller (MVC) splits an application into three separate layers
	 * so data, logic, and console menus stay clean and organized.
	 *
	 *
	 * 1. MODEL (Package: model)
	 * - What it is: Plain Java classes representing the real-world objects.
	 * - DO put here:
	 *   * Data fields (id, name, salary)
	 *   * Constructors (super(...))
	 *   * Getters & Setters
	 *   * Business math (calculateSalary())
	 *   * toString() / toCSV() formatting
	 * - NEVER put here:
	 *   * System.out.println(...)
	 *   * Scanner keyboard input
	 *   * CSV file reading/writing (BufferedReader / FileWriter)
	 *   * Master ArrayList of all records
	 *
	 *
	 * 2. CONTROLLER (Package: controller)
	 * - What it is: The middleman / traffic cop connecting View and Model.
	 * - DO put here:
	 *   * Master ArrayList<...>
	 *   * Add, Search, Remove methods
	 *   * Factory method (createEmployee(...))
	 *   * CSV File I/O (loadFromCSV, saveToCSV)
	 *   * Validation logic
	 * - NEVER put here:
	 *   * System.out.println menus
	 *   * Scanner user prompts
	 *   * Salary/tax math formulas
	 *
	 *
	 * 3. VIEW / MAIN (Package: view or root)
	 * - What it is: The user interface the user sees and interacts with.
	 * - DO put here:
	 *   * public static void main
	 *   * Printing menus & results (System.out.println)
	 *   * Scanner reading user choices
	 *   * Calling Controller methods
	 * - NEVER put here:
	 *   * Direct CSV file access
	 *   * Storing the master ArrayList
	 *   * Calculating formulas manually
	 *
	 *
	 * GOLDEN RULE OF THUMB:
	 * - View asks the user -> passes raw input to Controller.
	 * - Controller updates the Model & CSV -> sends results back to View.
	 * - Model just holds data and does its own math.
	 *
	 */
}