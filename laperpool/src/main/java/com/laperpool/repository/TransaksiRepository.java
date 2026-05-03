package com.laperpool.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.laperpool.model.Customer;
import com.laperpool.model.Transaksi;

public interface TransaksiRepository extends JpaRepository<Transaksi, Integer> {

    List<Transaksi> findByLangganan_Customer(Customer customer);
}