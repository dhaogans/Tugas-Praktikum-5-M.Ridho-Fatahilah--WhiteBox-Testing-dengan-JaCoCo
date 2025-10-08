package com.praktikum.whitebox.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class KategoriTest {

    @Test
    void testConstructorKosongDanSetterGetter() {
        Kategori k = new Kategori();
        k.setKode("KT001");
        k.setNama("Elektronik");
        k.setDeskripsi("Peralatan elektronik rumah tangga");
        k.setAktif(true);

        assertEquals("KT001", k.getKode());
        assertEquals("Elektronik", k.getNama());
        assertEquals("Peralatan elektronik rumah tangga", k.getDeskripsi());
        assertTrue(k.isAktif());
    }

    @Test
    void testConstructorDenganParameter() {
        Kategori k = new Kategori("KT002", "Makanan", "Produk makanan ringan");
        assertEquals("KT002", k.getKode());
        assertEquals("Makanan", k.getNama());
        assertEquals("Produk makanan ringan", k.getDeskripsi());
        assertTrue(k.isAktif()); // default true
    }

    @Test
    void testEqualsDanHashCode_SamaKode() {
        Kategori k1 = new Kategori("KT003", "Minuman", "Dingin");
        Kategori k2 = new Kategori("KT003", "Minuman", "Segar");
        assertEquals(k1, k2);
        assertEquals(k1.hashCode(), k2.hashCode());
    }

    @Test
    void testEquals_BedaKode() {
        Kategori k1 = new Kategori("KT004", "Pakaian", "Baju");
        Kategori k2 = new Kategori("KT005", "Aksesoris", "Sepatu");
        assertNotEquals(k1, k2);
    }

    @Test
    void testEquals_DenganObjekSamaDanNull() {
        Kategori k1 = new Kategori("KT006", "Mainan", "Anak");
        assertEquals(k1, k1); // sama objek
        assertNotEquals(k1, null); // dibandingkan null
    }

    @Test
    void testEquals_DenganObjekBedaTipe() {
        Kategori k1 = new Kategori("KT007", "Buku", "Pelajaran");
        assertNotEquals(k1, "String"); // beda class
    }

    @Test
    void testHashCode_TidakNull() {
        Kategori k1 = new Kategori("KT008", "Olahraga", "Alat fitness");
        assertNotNull(k1.hashCode());
    }

    @Test
    void testToString_MengandungSemuaField() {
        Kategori k = new Kategori("KT009", "Kesehatan", "Obat dan alat medis");
        k.setAktif(false);
        String result = k.toString();

        assertTrue(result.contains("KT009"));
        assertTrue(result.contains("Kesehatan"));
        assertTrue(result.contains("Obat dan alat medis"));
        assertTrue(result.contains("false"));
    }
}