/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Constructor;

/**
 *
 * @author LEGION
 */
public class Device2 {
    int modelYear;
    int modelNumber;
    
    public Device2(int year, int number){
        modelYear = year;
        modelNumber = number;
    }
    
    public static void main(String[] args){
        Device2 myBrand = new Device2(2021, 9894);
        System.out.println(myBrand.modelYear + " " + myBrand.modelNumber);
    }
}
