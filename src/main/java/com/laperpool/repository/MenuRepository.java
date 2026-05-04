package com.laperpool.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.laperpool.model.Menu;

public interface MenuRepository extends JpaRepository<Menu, Integer> {
}