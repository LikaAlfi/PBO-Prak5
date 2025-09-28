/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package praktikum6;

/**
 *
 * @author SYSTEM SSSD SATA
 */
// Kelas Hewan
class Hewan {
    // Method bersuara
    public void bersuara() {
        System.out.println("Hewan bersuara");
    }

    // Method makan pertama (overloading 1)
    public void makan(String makanan) {
        System.out.println("Hewan makan " + makanan);
    }

    // Method makan kedua (overloading 2)
    public void makan(String makanan, int jumlah) {
        System.out.println("Hewan makan " + jumlah + " porsi " + makanan);
    }
}