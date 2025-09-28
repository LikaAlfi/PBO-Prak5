/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package praktikum6_tugas;

/**
 *
 * @author SYSTEM SSSD SATA
 */
import java.util.ArrayList;
import java.util.List;

public class KeranjangBelanja {
    private List<Produk> daftarProduk;

    public KeranjangBelanja() {
        daftarProduk = new ArrayList<>();
    }

    public void tambahProduk(Produk p) {
        daftarProduk.add(p);
    }

    public double totalSebelumDiskon() {
        double total = 0;
        for (Produk p : daftarProduk) total += p.getHarga();
        return total;
    }

    public double totalDiskon() {
        double totalDiskon = 0;
        for (Produk p : daftarProduk) totalDiskon += p.hitungDiskon();
        return totalDiskon;
    }

    public double totalSetelahDiskon() {
        return totalSebelumDiskon() - totalDiskon();
    }

    public List<Produk> getDaftarProduk() {
        return daftarProduk;
    }
}