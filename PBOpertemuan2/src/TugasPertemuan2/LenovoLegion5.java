/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasPertemuan2;

/**
 *
 * @author LEGION
 */
public class LenovoLegion5 extends GamingLaptop implements PerformanceInterface, DisplayInterface, ConnectivityInterface {

    private String keyboardType; // Atribut private pertama
    private String coolingSystem; // Atribut private kedua

    // Constructor menggunakan super
    public LenovoLegion5(String GPU, String CPU, String keyboardType, String coolingSystem) {
        super(GPU, CPU); // Memanggil constructor superclass
        this.keyboardType = keyboardType;
        this.coolingSystem = coolingSystem;
    }

    // Getter dan Setter untuk keyboardType
    public String getKeyboardType() {
        return keyboardType;
    }

    public void setKeyboardType(String keyboardType) {
        this.keyboardType = keyboardType;
    }

    // Getter dan Setter untuk coolingSystem
    public String getCoolingSystem() {
        return coolingSystem;
    }

    public void setCoolingSystem(String coolingSystem) {
        this.coolingSystem = coolingSystem;
    }

    // Override method showSpecs untuk menambahkan atribut subclass
    public void showSpecs() {
        super.showSpecs(); // Memanggil method dari superclass
        System.out.println("Keyboard Type: " + this.keyboardType);
        System.out.println("Cooling System: " + this.coolingSystem);
    }

    // Implementasi method dari PerformanceInterface
    public void boostPerformance() {
        System.out.println("Boosting performance for gaming");
    }

    public void monitorTemperature() {
        System.out.println("Monitoring CPU and GPU temperature");
    }

    public void adjustFanSpeed() {
        System.out.println("Adjusting fan speed based on performance mode");
    }

    // Implementasi method dari DisplayInterface
    public void adjustBrightness() {
        System.out.println("Display Brightness 80%");
    }

    public void changeRefreshRate() {
        System.out.println("Refresh Rate Changed to 165Hz");
    }

    public void enableHDR() {
        System.out.println("HDR Enabled");
    }

    // Implementasi method dari ConnectivityInterface
    public void enableWifi() {
        System.out.println("WiFi Enabled");
    }

    public void enableBluetooth() {
        System.out.println("Bluetooth enabled");
    }

    public void connectExternalDisplay() {
        System.out.println("Connected to external displays");
    }

    public static void main(String[] args) {
        // Membuat objek LenovoLegion5
        LenovoLegion5 myLaptop = new LenovoLegion5(
                "Nvidia RTX 3060",
                "Intel Core I7 12700H",
                "RGB Backlit",
                "Dual Fan Cooling"
        );

        // Shows Laptop Specs
        System.out.println("=== SPESIFIKASI LAPTOP ===");
        myLaptop.showSpecs();

        System.out.println("\n=== TESTING PERFORMANCE FEATURES ===");
        myLaptop.boostPerformance();
        myLaptop.monitorTemperature();
        myLaptop.adjustFanSpeed();

        System.out.println("\n=== TESTING DISPLAY FEATURES ===");
        myLaptop.adjustBrightness();
        myLaptop.changeRefreshRate();
        myLaptop.enableHDR();

        System.out.println("\n=== TESTING CONNECTIVITY FEATURES ===");
        myLaptop.enableWifi();
        myLaptop.enableBluetooth();
        myLaptop.connectExternalDisplay();

        // Encapsulation
        System.out.println("\n=== DEMONSTRASI ENCAPSULATION ===");
        System.out.println("Keyboard Type (via getter): " + myLaptop.getKeyboardType());
        System.out.println("Cooling System (via getter): " + myLaptop.getCoolingSystem());

        // Mengubah nilai menggunakan setter
        myLaptop.setKeyboardType("Mechanical RGB");
        myLaptop.setCoolingSystem("Triple Fan Cooling");

        System.out.println("\nSetelah diubah:");
        System.out.println("Keyboard Type: " + myLaptop.getKeyboardType());
        System.out.println("Cooling System: " + myLaptop.getCoolingSystem());
    }

}
