package com.praktikum.whitebox.util;

import com.praktikum.whitebox.model.Kategori;
import com.praktikum.whitebox.model.Produk;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ValidationUtilsTest {

    // --- Kode Produk ---
    @Test
    void testIsValidKodeProduk_BatasDanTidakValid() {
        assertFalse(ValidationUtils.isValidKodeProduk(null));
        assertFalse(ValidationUtils.isValidKodeProduk("   "));
        assertFalse(ValidationUtils.isValidKodeProduk("AB"));
        assertFalse(ValidationUtils.isValidKodeProduk("ABCDEFGHIJK"));
        assertTrue(ValidationUtils.isValidKodeProduk("A123"));
    }

    @Test
    void testIsValidKodeProduk_BatasTepat() {
        assertTrue(ValidationUtils.isValidKodeProduk("ABC"));
        assertTrue(ValidationUtils.isValidKodeProduk("ABCDEFGHIJ"));
        assertFalse(ValidationUtils.isValidKodeProduk("AB@1"));
        assertTrue(ValidationUtils.isValidKodeProduk("AbC123"));
        assertTrue(ValidationUtils.isValidKodeProduk("12345"));
        assertTrue(ValidationUtils.isValidKodeProduk("ABCDE"));
    }

    // --- Nama Produk ---
    @Test
    void testIsValidNama_BatasDanTidakValid() {
        assertFalse(ValidationUtils.isValidNama(null));
        assertFalse(ValidationUtils.isValidNama("  "));
        assertFalse(ValidationUtils.isValidNama("AB"));
        assertTrue(ValidationUtils.isValidNama("Laptop Bagus"));
        assertTrue(ValidationUtils.isValidNama("ABC"));
        String panjang = "A".repeat(100);
        assertTrue(ValidationUtils.isValidNama(panjang));
        assertFalse(ValidationUtils.isValidNama("A".repeat(101)));
    }

    // --- Harga ---
    @Test
    void testIsValidHarga() {
        assertFalse(ValidationUtils.isValidHarga(0.0));
        assertFalse(ValidationUtils.isValidHarga(-10.0));
        assertTrue(ValidationUtils.isValidHarga(1.0));
        assertTrue(ValidationUtils.isValidHarga(5000.0));
        assertFalse(ValidationUtils.isValidHarga(Double.NEGATIVE_INFINITY));
    }

    // --- Stok & Stok Minimum ---
    @Test
    void testIsValidStokDanStokMinimum() {
        assertTrue(ValidationUtils.isValidStok(0));
        assertFalse(ValidationUtils.isValidStok(-1));
        assertTrue(ValidationUtils.isValidStokMinimum(1));
        assertTrue(ValidationUtils.isValidStokMinimum(0));
        assertFalse(ValidationUtils.isValidStokMinimum(-5));
    }

    // --- Validasi Produk ---
    @Test
    void testIsValidProduk_NullDanFieldTidakValid() {
        assertFalse(ValidationUtils.isValidProduk(null));
        Produk produk = new Produk("A1", "", "Elektronik", -100.0, -1, -2);
        assertFalse(ValidationUtils.isValidProduk(produk));
    }

    @Test
    void testIsValidProduk_Valid() {
        Produk produk = new Produk("P001", "Laptop", "Elektronik", 15000.0, 10, 5);
        assertTrue(ValidationUtils.isValidProduk(produk));
    }

    @Test
    void testIsValidProduk_FieldNamaTidakValid() {
        Produk produk = new Produk("P001", "  ", "Elektronik", 1000.0, 10, 5);
        assertFalse(ValidationUtils.isValidProduk(produk));
    }

    @Test
    void testIsValidProduk_FieldHargaTidakValid() {
        Produk produk = new Produk("P001", "Laptop", "Elektronik", -1.0, 10, 5);
        assertFalse(ValidationUtils.isValidProduk(produk));
    }

    @Test
    void testIsValidProduk_FieldStokTidakValid() {
        Produk produk = new Produk("P001", "Laptop", "Elektronik", 10000.0, -10, 5);
        assertFalse(ValidationUtils.isValidProduk(produk));
    }

    @Test
    void testIsValidProduk_StokMinimumLebihBesar() {
        Produk produk = new Produk("P002", "Keyboard", "Elektronik", 20000.0, 5, 10);
        assertFalse(ValidationUtils.isValidProduk(produk));
    }

    @Test
    void testIsValidProduk_KategoriKosong() {
        Produk produk = new Produk("P003", "Mouse", "", 10000.0, 5, 1);
        assertTrue(ValidationUtils.isValidProduk(produk));
    }

    @Test
    void testIsValidProduk_StokSamaDenganStokMinimum() {
        Produk produk = new Produk("P004", "Monitor", "Elektronik", 20000.0, 5, 5);
        assertTrue(ValidationUtils.isValidProduk(produk));
    }

    @Test
    void testIsValidProduk_KombinasiField() {
        Produk produk = new Produk("P01", " ", "Elektronik", 1000.0, 1, 0);
        assertFalse(ValidationUtils.isValidProduk(produk));
    }

    // --- Validasi Kategori ---
    @Test
    void testIsValidKategori_BerbagaiKondisi() {
        assertFalse(ValidationUtils.isValidKategori(null));

        Kategori panjang = new Kategori("K01", "Elektronik", "A".repeat(501));
        assertFalse(ValidationUtils.isValidKategori(panjang));

        Kategori valid = new Kategori("K01", "Elektronik", null);
        assertTrue(ValidationUtils.isValidKategori(valid));

        Kategori kosong = new Kategori("K01", "Elektronik", "");
        assertTrue(ValidationUtils.isValidKategori(kosong));

        Kategori pendek = new Kategori("K01", "Elektronik", "Bagian dari produk teknologi");
        assertTrue(ValidationUtils.isValidKategori(pendek));

        Kategori namaNull = new Kategori("K01", null, "Deskripsi pendek");
        assertFalse(ValidationUtils.isValidKategori(namaNull));

        String batas500 = "A".repeat(500);
        Kategori batas = new Kategori("K04", "Elektronik", batas500);
        assertTrue(ValidationUtils.isValidKategori(batas));
    }

    // --- Persentase ---
    @Test
    void testIsValidPersentase_BerbagaiNilai() {
        assertTrue(ValidationUtils.isValidPersentase(0));
        assertTrue(ValidationUtils.isValidPersentase(50));
        assertTrue(ValidationUtils.isValidPersentase(99));
        assertTrue(ValidationUtils.isValidPersentase(100));
        assertFalse(ValidationUtils.isValidPersentase(-1));
        assertFalse(ValidationUtils.isValidPersentase(101));
        assertFalse(ValidationUtils.isValidPersentase(Integer.MIN_VALUE));
        assertFalse(ValidationUtils.isValidPersentase(Integer.MAX_VALUE));
    }

    // --- Kuantitas ---
    @Test
    void testIsValidKuantitas_BerbagaiNilai() {
        assertFalse(ValidationUtils.isValidKuantitas(0));
        assertFalse(ValidationUtils.isValidKuantitas(-1));
        assertFalse(ValidationUtils.isValidKuantitas(Integer.MIN_VALUE));
        assertTrue(ValidationUtils.isValidKuantitas(1));
        assertTrue(ValidationUtils.isValidKuantitas(5));
        assertTrue(ValidationUtils.isValidKuantitas(999999));
    }

    // Kasus batas & ekstrem
    @Test
    void testPrivateConstructorCoverage() {
        // Memanggil constructor untuk cover default private ValidationUtils()
        new ValidationUtils();
    }

    @Test
    void testIsValidHarga_EkstrimDanBatas() {
        assertTrue(ValidationUtils.isValidHarga(999_999_999));   // ✅ valid
        assertFalse(ValidationUtils.isValidHarga(1_000_000_001)); // ✅ invalid
        assertTrue(ValidationUtils.isValidHarga(Double.POSITIVE_INFINITY)); // ✅ sesuai implementasi
        assertTrue(ValidationUtils.isValidHarga(Double.NaN)); // ✅ sesuai implementasi
    }

    @Test
    void testIsValidStok_BatasAtasDanBawah() {
        assertTrue(ValidationUtils.isValidStok(1_000_000));
        assertFalse(ValidationUtils.isValidStok(1_000_001));
    }

    @Test
    void testIsValidStokMinimum_BatasAtasDanBawah() {
        assertTrue(ValidationUtils.isValidStokMinimum(1000));
        assertFalse(ValidationUtils.isValidStokMinimum(1001));
    }

    @Test
    void testIsValidKodeKategori_VariasiHurufKecilDanKarakter() {
        assertTrue(ValidationUtils.isValidKodeKategori("abc123"));
        assertFalse(ValidationUtils.isValidKodeKategori("AB#C"));
        assertFalse(ValidationUtils.isValidKodeKategori(""));
        assertFalse(ValidationUtils.isValidKodeKategori("  "));
    }

    @Test
    void testIsValidKuantitas_BatasAtasDanLebihDariBatas() {
        assertTrue(ValidationUtils.isValidKuantitas(999_999));
        assertFalse(ValidationUtils.isValidKuantitas(1_000_000));
    }
}