package com.laperpool.repository;

import com.laperpool.model.Langganan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LanggananRepository extends JpaRepository<Langganan, Integer> {
}