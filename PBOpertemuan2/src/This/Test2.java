/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package This;

/**
 *
 * @author LEGION
 */
public class Test2 {

    int modelYear;
    String modelName;

    // Constructor with one parameter
    public Test2(String modelName) {
        // Call the two-parameter constructor to reuse code and set a default year    
        this(2020, modelName);
    }

    // Constructor with two parameters
    public Test2(int modelYear, String modelName) {
        // Use 'this' to assign values to the class variables
        this.modelYear = modelYear;
        this.modelName = modelName;
    }

    // Method to print car information
    public void printInfo() {
        System.out.println(modelYear + " " + modelName);
    }

    public static void main(String[] args) {
        // Create a car with only model name (uses default year)
        Test2 car1 = new Test2("Corvette");

        // Create a car with both model year and name
        Test2 car2 = new Test2 (1969, "Mustang");

        car1.printInfo();
        car2.printInfo();
    }
}