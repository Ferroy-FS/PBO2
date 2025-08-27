/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Constructor;

/**
 *
 * @author LEGION
 */
public class Device {
    String Power;
    
    public Device (String P){
    Power = P;
    }
    
    public static void main(String[] args){
        Device myDevice = new Device("");
        System.out.println(myDevice.Power);
    }
}