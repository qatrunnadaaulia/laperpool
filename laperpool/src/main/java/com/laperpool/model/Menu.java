package com.laperpool.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "menu")
public class Menu {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_paket")
    private Integer idPaket;

    @Column(name = "nama_paket")
    private String namaPaket;

    @Column(name = "deskripsi")
    private String deskripsi;

    @Column(name = "harga_per_hari")
    private BigDecimal hargaPerHari;

    @Column(name = "gambar")
    private String gambar;

    // ===== GETTER & SETTER =====

    public Integer getIdPaket() {
        return idPaket;
    }

    public void setIdPaket(Integer idPaket) {
        this.idPaket = idPaket;
    }

    public String getNamaPaket() {
        return namaPaket;
    }

    public void setNamaPaket(String namaPaket) {
        this.namaPaket = namaPaket;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }

    public BigDecimal getHargaPerHari() {
        return hargaPerHari;
    }

    public void setHargaPerHari(BigDecimal hargaPerHari) {
        this.hargaPerHari = hargaPerHari;
    }

    public String getGambar() {
        return gambar;
    }

    public void setGambar(String gambar) {
        this.gambar = gambar;
    }
}