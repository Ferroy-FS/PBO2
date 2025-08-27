/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasPertemuan2;

/**
 *
 * @author LEGION
 */
public class GamingLaptop {
    private String GPU;
    private String CPU;
    
    // Constructor
    public GamingLaptop(String GPU, String CPU) {
        this.GPU = GPU;
        this.CPU = CPU;
    }
    
    // Getter dan Setter untuk GPU
    public String getGPU() {
        return GPU;
    }
    
    public void setGPU(String GPU) {
        this.GPU = GPU;
    }
    
    // Getter dan Setter untuk CPU
    public String getCPU() {
        return CPU;
    }
    
    public void setCPU(String CPU) {
        this.CPU = CPU;
    }
    
    // Method untuk menampilkan spesifikasi
    public void showSpecs() {
        System.out.println("GPU: " + this.GPU);
        System.out.println("CPU: " + this.CPU);
    }
}
