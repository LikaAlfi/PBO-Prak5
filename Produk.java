/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package praktikum6_tugas;

/**
 *
 * @author SYSTEM SSSD SATA
 */
// Kelas Abstrak Produk
abstract class Produk {
    private String nama;
    private double harga;

    // Constructor
    public Produk(String nama, double harga) {
        this.nama = nama;
        this.harga = harga;
    }

    // Getter dan Setter
    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public double getHarga() {
        return harga;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }

    // Metode abstrak untuk menghitung diskon
    public abstract double hitungDiskon();

    // Metode untuk menghitung harga setelah diskon
    public double getHargaSetelahDiskon() {
        return harga - hitungDiskon();
    }
}