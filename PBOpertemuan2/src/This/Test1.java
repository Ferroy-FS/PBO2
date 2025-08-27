/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package This;

/**
 *
 * @author LEGION
 */
public class Test1 {
    String x;  // Class variable x

    // Constructor with one parameter x
    public Test1(String x) {
        this.x = x; // refers to the class variable x
    }

    public static void main(String[] args) {
        // Create an object of Test1 and pass the value 5 to the constructor
        Test1 myTes = new Test1("Device");
        System.out.println("Value of x = " + myTes.x);
    }
}