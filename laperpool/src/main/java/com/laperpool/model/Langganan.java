package com.laperpool.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "langganan")
public class Langganan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_langganan")
    private Integer idLangganan;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @ManyToOne
    @JoinColumn(name = "id_paket")
    private Menu menu;

    @Column(name = "tanggal_mulai")
    private LocalDateTime tanggalMulai;

    @Column(name = "status_aktif")
    private Boolean statusAktif;

    @Column(name = "durasi_hari")
    private Integer durasiHari;

    @Column(name = "status_langganan")
    private String statusLangganan;

    public Integer getIdLangganan() {
        return idLangganan;
    }

    public void setIdLangganan(Integer idLangganan) {
        this.idLangganan = idLangganan;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Menu getMenu() {
        return menu;
    }

    public void setMenu(Menu menu) {
        this.menu = menu;
    }

    public LocalDateTime getTanggalMulai() {
        return tanggalMulai;
    }

    public void setTanggalMulai(LocalDateTime tanggalMulai) {
        this.tanggalMulai = tanggalMulai;
    }

    public Boolean getStatusAktif() {
        return statusAktif;
    }

    public void setStatusAktif(Boolean statusAktif) {
        this.statusAktif = statusAktif;
    }

    public Integer getDurasiHari() {
        return durasiHari;
    }

    public void setDurasiHari(Integer durasiHari) {
        this.durasiHari = durasiHari;
    }

    public String getStatusLangganan() {
        return statusLangganan;
    }

    public void setStatusLangganan(String statusLangganan) {
        this.statusLangganan = statusLangganan;
    }
}