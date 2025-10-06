package com.praktikum.whitebox.service;

import com.praktikum.whitebox.model.Produk;
import com.praktikum.whitebox.repository.RepositoryProduk;
import com.praktikum.whitebox.util.ValidationUtils;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Final Test ServiceInventaris (Full Coverage)")
public class ServiceInventarisTest {

    @Mock
    private RepositoryProduk mockRepo;

    private ServiceInventaris service;
    private Produk produkAktif;
    private Produk produkNonAktif;

    @BeforeEach
    void setUp() {
        service = new ServiceInventaris(mockRepo);
        produkAktif = new Produk("P001", "Laptop", "Elektronik", 10000, 10, 5);
        produkNonAktif = new Produk("P002", "Mouse", "Elektronik", 5000, 0, 1);
        produkNonAktif.setAktif(false);
    }

    // ============ tambahProduk ============
    @Test
    void testTambahProdukInvalid() {
        // ValidationUtils.isValidProduk -> false
        Produk produkInvalid = new Produk();
        assertFalse(service.tambahProduk(produkInvalid));
        verify(mockRepo, never()).simpan(any());
    }

    @Test
    void testTambahProdukSudahAda() {
        when(mockRepo.cariByKode("P001")).thenReturn(Optional.of(produkAktif));
        assertFalse(service.tambahProduk(produkAktif));
    }

    @Test
    void testTambahProdukBerhasil() {
        when(mockRepo.cariByKode("P001")).thenReturn(Optional.empty());
        when(mockRepo.simpan(produkAktif)).thenReturn(true);
        assertTrue(service.tambahProduk(produkAktif));
    }

    // ============ hapusProduk ============
    @Test
    void testHapusProdukKodeInvalid() {
        assertFalse(service.hapusProduk("")); // invalid
    }

    @Test
    void testHapusProdukTidakDitemukan() {
        when(mockRepo.cariByKode("P001")).thenReturn(Optional.empty());
        assertFalse(service.hapusProduk("P001"));
    }

    @Test
    void testHapusProdukMasihAdaStok() {
        Produk produkStok = new Produk("P001", "Laptop", "Elektronik", 1000, 5, 1);
        when(mockRepo.cariByKode("P001")).thenReturn(Optional.of(produkStok));
        assertFalse(service.hapusProduk("P001"));
    }

    @Test
    void testHapusProdukBerhasil() {
        Produk produkKosong = new Produk("P001", "Laptop", "Elektronik", 1000, 0, 1);
        when(mockRepo.cariByKode("P001")).thenReturn(Optional.of(produkKosong));
        when(mockRepo.hapus("P001")).thenReturn(true);
        assertTrue(service.hapusProduk("P001"));
    }

    // ============ cariProdukByKode ============
    @Test
    void testCariProdukByKodeInvalid() {
        assertTrue(service.cariProdukByKode("").isEmpty());
    }

    @Test
    void testCariProdukByKodeValid() {
        when(mockRepo.cariByKode("P001")).thenReturn(Optional.of(produkAktif));
        assertTrue(service.cariProdukByKode("P001").isPresent());
    }

    // ============ updateStok ============
    @Test
    void testUpdateStokKodeInvalid() {
        assertFalse(service.updateStok("", 10));
    }

    @Test
    void testUpdateStokNegatif() {
        assertFalse(service.updateStok("P001", -1));
    }

    @Test
    void testUpdateStokProdukTidakAda() {
        when(mockRepo.cariByKode("P001")).thenReturn(Optional.empty());
        assertFalse(service.updateStok("P001", 5));
    }

    @Test
    void testUpdateStokBerhasil() {
        when(mockRepo.cariByKode("P001")).thenReturn(Optional.of(produkAktif));
        when(mockRepo.updateStok("P001", 20)).thenReturn(true);
        assertTrue(service.updateStok("P001", 20));
    }

    // ============ keluarStok ============
    @Test
    void testKeluarStokKodeInvalid() {
        assertFalse(service.keluarStok("", 5));
    }

    @Test
    void testKeluarStokJumlahInvalid() {
        assertFalse(service.keluarStok("P001", 0));
    }

    @Test
    void testKeluarStokProdukTidakAda() {
        when(mockRepo.cariByKode("P001")).thenReturn(Optional.empty());
        assertFalse(service.keluarStok("P001", 5));
    }

    @Test
    void testKeluarStokProdukTidakAktif() {
        when(mockRepo.cariByKode("P002")).thenReturn(Optional.of(produkNonAktif));
        assertFalse(service.keluarStok("P002", 5));
    }

    @Test
    void testKeluarStokStokKurang() {
        when(mockRepo.cariByKode("P001")).thenReturn(Optional.of(produkAktif));
        assertFalse(service.keluarStok("P001", 50));
    }

    @Test
    void testKeluarStokBerhasil() {
        when(mockRepo.cariByKode("P001")).thenReturn(Optional.of(produkAktif));
        when(mockRepo.updateStok("P001", 5)).thenReturn(true);
        assertTrue(service.keluarStok("P001", 5));
    }

    // ============ masukStok ============
    @Test
    void testMasukStokKodeInvalid() {
        assertFalse(service.masukStok("", 5));
    }

    @Test
    void testMasukStokJumlahInvalid() {
        assertFalse(service.masukStok("P001", 0));
    }

    @Test
    void testMasukStokProdukTidakAda() {
        when(mockRepo.cariByKode("P001")).thenReturn(Optional.empty());
        assertFalse(service.masukStok("P001", 5));
    }

    @Test
    void testMasukStokProdukTidakAktif() {
        when(mockRepo.cariByKode("P002")).thenReturn(Optional.of(produkNonAktif));
        assertFalse(service.masukStok("P002", 5));
    }

    @Test
    void testMasukStokBerhasil() {
        when(mockRepo.cariByKode("P001")).thenReturn(Optional.of(produkAktif));
        when(mockRepo.updateStok("P001", 15)).thenReturn(true);
        assertTrue(service.masukStok("P001", 5));
    }

    // ============ delegasi method ============
    @Test
    void testGetProdukStokMenipis() {
        when(mockRepo.cariProdukStokMenipis()).thenReturn(Collections.singletonList(produkAktif));
        assertEquals(1, service.getProdukStokMenipis().size());
    }

    @Test
    void testGetProdukStokHabis() {
        when(mockRepo.cariProdukStokHabis()).thenReturn(Collections.singletonList(produkNonAktif));
        assertEquals(1, service.getProdukStokHabis().size());
    }

    // ============ hitungTotalNilaiInventaris ============
    @Test
    void testHitungTotalNilaiInventaris() {
        when(mockRepo.cariSemua()).thenReturn(Arrays.asList(produkAktif, produkNonAktif));
        double expected = produkAktif.getHarga() * produkAktif.getStok();
        assertEquals(expected, service.hitungTotalNilaiInventaris(), 0.001);
    }

    // ============ hitungTotalStok ============
    @Test
    void testHitungTotalStok() {
        when(mockRepo.cariSemua()).thenReturn(Arrays.asList(produkAktif, produkNonAktif));
        int expected = produkAktif.getStok();
        assertEquals(expected, service.hitungTotalStok());
    }
    @Test
    @DisplayName("Cari produk berdasarkan nama")
    void testCariProdukByNama() {
        Produk p1 = new Produk("P010", "Laptop Asus", "Elektronik", 12000, 3, 1);
        when(mockRepo.cariByNama("Laptop")).thenReturn(Collections.singletonList(p1));

        List<Produk> hasil = service.cariProdukByNama("Laptop");

        assertEquals(1, hasil.size());
        assertEquals("P010", hasil.get(0).getKode());
        verify(mockRepo).cariByNama("Laptop");
    }

    @Test
    @DisplayName("Cari produk berdasarkan kategori")
    void testCariProdukByKategori() {
        Produk p1 = new Produk("P011", "Kamera", "Elektronik", 5000, 2, 1);
        when(mockRepo.cariByKategori("Elektronik")).thenReturn(Collections.singletonList(p1));

        List<Produk> hasil = service.cariProdukByKategori("Elektronik");

        assertEquals(1, hasil.size());
        assertEquals("P011", hasil.get(0).getKode());
        verify(mockRepo).cariByKategori("Elektronik");
    }

}