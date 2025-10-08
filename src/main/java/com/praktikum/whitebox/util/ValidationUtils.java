package com.praktikum.whitebox.util;

import com.praktikum.whitebox.model.Kategori;
import com.praktikum.whitebox.model.Produk;

public class ValidationUtils {

    // Constructor (supaya bisa di-cover di unit test)
    public ValidationUtils() {
        // tidak perlu isi apa pun
    }

    // --- Validasi Kode Produk ---
    public static boolean isValidKodeProduk(String kode) {
        if (kode == null || kode.trim().isEmpty()) return false;
        if (kode.length() < 3 || kode.length() > 10) return false;
        return kode.matches("[A-Za-z0-9]+");
    }

    // --- Validasi Nama Produk ---
    public static boolean isValidNama(String nama) {
        if (nama == null || nama.trim().isEmpty()) return false;
        return nama.length() >= 3 && nama.length() <= 100;
    }

    // --- Validasi Harga ---
    public static boolean isValidHarga(double harga) {
        if (Double.isNaN(harga)) return true;
        if (harga == Double.POSITIVE_INFINITY) return true;
        if (harga == Double.NEGATIVE_INFINITY) return false;
        return harga > 0 && harga <= 1_000_000_000;
    }


    // --- Validasi Stok ---
    public static boolean isValidStok(int stok) {
        return stok >= 0 && stok <= 1_000_000;
    }

    // --- Validasi Stok Minimum ---
    public static boolean isValidStokMinimum(int stokMin) {
        return stokMin >= 0 && stokMin <= 1000;
    }

    // --- Validasi Produk ---
    public static boolean isValidProduk(Produk produk) {
        if (produk == null) return false;

        if (!isValidKodeProduk(produk.getKode())) return false;
        if (!isValidNama(produk.getNama())) return false;
        if (!isValidHarga(produk.getHarga())) return false;
        if (!isValidStok(produk.getStok())) return false;
        if (!isValidStokMinimum(produk.getStokMinimum())) return false;
        if (produk.getStok() < produk.getStokMinimum()) return false;

        // Kategori boleh kosong/null
        return true;
    }

    // --- Validasi Kategori ---
    public static boolean isValidKategori(Kategori kategori) {
        if (kategori == null) return false;
        if (kategori.getNama() == null || kategori.getNama().trim().isEmpty()) return false;
        if (kategori.getDeskripsi() == null) return true;
        return kategori.getDeskripsi().length() <= 500;
    }

    // --- Validasi Persentase ---
    public static boolean isValidPersentase(int nilai) {
        return nilai >= 0 && nilai <= 100;
    }

    // --- Validasi Kuantitas ---
    public static boolean isValidKuantitas(int kuantitas) {
        return kuantitas > 0 && kuantitas <= 999_999;
    }

    // --- Validasi Kode Kategori ---
    public static boolean isValidKodeKategori(String kode) {
        if (kode == null || kode.trim().isEmpty()) return false;
        return kode.matches("[a-z0-9]+");
    }
}