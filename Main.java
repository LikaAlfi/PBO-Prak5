/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package praktikum6_tugas;

/**
 *
 * @author SYSTEM SSSD SATA
 */
// Kelas Main untuk uji coba
public class Main {
    public static void main(String[] args) {
        KeranjangBelanja k = new KeranjangBelanja();

        // Contoh item (nama, harga)
        Produk buku = new Buku("Pemrograman Java", 120.0);
        Produk headphone = new Elektronik("Headphone", 350.0);
        Produk kaos = new Pakaian("Kaos", 80.0);

        k.tambahProduk(buku);
        k.tambahProduk(headphone);
        k.tambahProduk(kaos);

        System.out.println("============== Daftar Produk ==============");
        System.out.printf("%-20s %10s %10s %15s%n", "Nama Produk", "Harga", "Diskon", "Harga Akhir");
        System.out.println("-------------------------------------------");

        for (Produk p : k.getDaftarProduk()) {
            System.out.printf("%-20s %10.2f %10.2f %15.2f%n",
                    p.getNama(), p.getHarga(), p.hitungDiskon(), p.getHargaSetelahDiskon());
        }

        System.out.println("===========================================");
        System.out.printf("%-20s %10.2f%n", "Total Sebelum Diskon", k.totalSebelumDiskon());
        System.out.printf("%-20s %10.2f%n", "Total Diskon", k.totalDiskon());
        System.out.printf("%-20s %10.2f%n", "Total Setelah Diskon", k.totalSetelahDiskon());
    }
}