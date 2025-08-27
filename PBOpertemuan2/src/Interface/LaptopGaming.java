/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Interface;

/**
 *
 * @author LEGION
 */
public class LaptopGaming extends Device implements GPU, CPU {

    public void MultiCore() {
        System.out.println("Using Multi Core Acceleration");
    }

    public void SingleCore() {
        System.out.println("Using Single Core Acceleration");
    }

    public static void main(String[] args) {
        LaptopGaming games = new LaptopGaming();
        games.MultiCore();
        games.SingleCore();
        games.Performance();
    }
}
