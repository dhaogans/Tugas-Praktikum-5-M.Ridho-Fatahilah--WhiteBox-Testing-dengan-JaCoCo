package com.praktikum.whitebox.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProdukTest {

    @Test
    void testConstructorKosongDanSetterGetter() {
        Produk p = new Produk();
        p.setKode("P001");
        p.setNama("Laptop");
        p.setKategori("Elektronik");
        p.setHarga(5000000);
        p.setStok(10);
        p.setStokMinimum(2);
        p.setAktif(true);

        assertEquals("P001", p.getKode());
        assertEquals("Laptop", p.getNama());
        assertEquals("Elektronik", p.getKategori());
        assertEquals(5000000, p.getHarga());
        assertEquals(10, p.getStok());
        assertEquals(2, p.getStokMinimum());
        assertTrue(p.isAktif());
    }

    @Test
    void testConstructorDenganParameter() {
        Produk p = new Produk("P002", "HP", "Elektronik", 2000000, 5, 2);
        assertEquals("P002", p.getKode());
        assertEquals("HP", p.getNama());
        assertEquals("Elektronik", p.getKategori());
        assertEquals(2000000, p.getHarga());
        assertEquals(5, p.getStok());
        assertEquals(2, p.getStokMinimum());
        assertTrue(p.isAktif()); // default true
    }

    @Test
    void testIsStokHabisMenipisAman() {
        Produk p1 = new Produk("A", "X", "C", 1000, 0, 2);
        assertTrue(p1.isStokHabis());

        Produk p2 = new Produk("B", "Y", "C", 1000, 1, 2);
        assertTrue(p2.isStokMenipis());

        Produk p3 = new Produk("C", "Z", "C", 1000, 5, 2);
        assertTrue(p3.isStokAman());
    }

    @Test
    void testKurangiStok_Berhasil() {
        Produk p = new Produk("P003", "Mouse", "Elektronik", 50000, 10, 2);
        p.kurangiStok(3);
        assertEquals(7, p.getStok());
    }

    @Test
    void testKurangiStok_JumlahNegatif() {
        Produk p = new Produk("P004", "Keyboard", "Elektronik", 100000, 5, 1);
        assertThrows(IllegalArgumentException.class, () -> p.kurangiStok(0));
        assertThrows(IllegalArgumentException.class, () -> p.kurangiStok(-1));
    }

    @Test
    void testKurangiStok_JumlahLebihBesarDariStok() {
        Produk p = new Produk("P005", "Monitor", "Elektronik", 2000000, 2, 1);
        assertThrows(IllegalArgumentException.class, () -> p.kurangiStok(5));
    }

    @Test
    void testTambahStok_Berhasil() {
        Produk p = new Produk("P006", "Printer", "Elektronik", 1500000, 2, 1);
        p.tambahStok(3);
        assertEquals(5, p.getStok());
    }

    @Test
    void testTambahStok_JumlahNegatif() {
        Produk p = new Produk("P007", "Flashdisk", "Elektronik", 50000, 2, 1);
        assertThrows(IllegalArgumentException.class, () -> p.tambahStok(0));
        assertThrows(IllegalArgumentException.class, () -> p.tambahStok(-2));
    }

    @Test
    void testHitungTotalHarga_Berhasil() {
        Produk p = new Produk("P008", "SSD", "Elektronik", 1000000, 2, 1);
        assertEquals(2000000, p.hitungTotalHarga(2));
    }

    @Test
    void testHitungTotalHarga_JumlahNegatif() {
        Produk p = new Produk("P009", "RAM", "Elektronik", 300000, 2, 1);
        assertThrows(IllegalArgumentException.class, () -> p.hitungTotalHarga(0));
        assertThrows(IllegalArgumentException.class, () -> p.hitungTotalHarga(-1));
    }

    @Test
    void testEqualsDanHashCode() {
        Produk p1 = new Produk("X", "Nama", "Kategori", 1000, 1, 1);
        Produk p2 = new Produk("X", "Nama lain", "Kategori lain", 2000, 5, 1);
        Produk p3 = new Produk("Y", "Nama", "Kategori", 1000, 1, 1);

        assertEquals(p1, p1); // self
        assertEquals(p1, p2); // sama kode
        assertNotEquals(p1, p3); // beda kode
        assertNotEquals(p1, null); // null
        assertNotEquals(p1, "String"); // beda tipe
        assertEquals(p1.hashCode(), p2.hashCode());
    }

    @Test
    void testToStringMengandungSemuaField() {
        Produk p = new Produk("Z", "Kamera", "Elektronik", 2500000, 3, 1);
        p.setAktif(false);
        String result = p.toString();

        assertTrue(result.contains("Z"));
        assertTrue(result.contains("Kamera"));
        assertTrue(result.contains("Elektronik"));
        assertTrue(result.contains("2500000"));
        assertTrue(result.contains("3"));
        assertTrue(result.contains("1"));
        assertTrue(result.contains("false"));
    }


    // ================================
    // Test untuk isStokHabis()
    // ================================
    @Test
    void testIsStokHabis_true() {
        Produk p = new Produk("P01", "Produk A", "Kategori A", 1000, 0, 5);
        assertTrue(p.isStokHabis(), "Stok 0 harus dianggap habis");
    }

    @Test
    void testIsStokHabis_false() {
        Produk p = new Produk("P02", "Produk B", "Kategori B", 2000, 10, 5);
        assertFalse(p.isStokHabis(), "Stok > 0 tidak boleh dianggap habis");
    }

    // ================================
    // Test untuk isStokAman()
    // ================================
    @Test
    void testIsStokAman_true() {
        Produk p = new Produk("P03", "Produk C", "Kategori C", 3000, 10, 5);
        assertTrue(p.isStokAman(), "Stok > stokMinimum harus dianggap aman");
    }

    @Test
    void testIsStokAman_false_equal() {
        Produk p = new Produk("P04", "Produk D", "Kategori D", 4000, 5, 5);
        assertFalse(p.isStokAman(), "Stok == stokMinimum tidak boleh dianggap aman");
    }

    @Test
    void testIsStokAman_false_less() {
        Produk p = new Produk("P05", "Produk E", "Kategori E", 5000, 3, 5);
        assertFalse(p.isStokAman(), "Stok < stokMinimum tidak boleh dianggap aman");
    }

    // ================================
    // Test untuk isStokMenipis()
    // ================================
    @Test
    void testIsStokMenipis_true() {
        Produk p = new Produk("P06", "Produk F", "Kategori F", 6000, 3, 5);
        assertTrue(p.isStokMenipis(), "Stok > 0 dan <= stokMinimum harus dianggap menipis");
    }

    @Test
    void testIsStokMenipis_false_stok0() {
        Produk p = new Produk("P07", "Produk G", "Kategori G", 7000, 0, 5);
        assertFalse(p.isStokMenipis(), "Stok 0 harus dianggap habis, bukan menipis");
    }

    @Test
    void testIsStokMenipis_false_stokBesar() {
        Produk p = new Produk("P08", "Produk H", "Kategori H", 8000, 10, 5);
        assertFalse(p.isStokMenipis(), "Stok > stokMinimum tidak boleh dianggap menipis");
    }
}
