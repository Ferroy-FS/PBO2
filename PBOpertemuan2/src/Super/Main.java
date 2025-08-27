/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Super;

/**
 *
 * @author LEGION
 */
class Animal {

    public void animalSound() {
        System.out.println("The animal makes a sound");
    }
}

class Dog extends Animal {

    public void animalSound() {
        super.animalSound(); // Call the parent method
        System.out.println("The dog says: bow wow");
    }
}

public class Main {

    public static void main(String[] args) {
        Dog myDog = new Dog();
        myDog.animalSound();
    }
}
