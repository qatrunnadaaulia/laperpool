package com.laperpool.service;

import java.util.List;

import com.laperpool.model.Menu;

public interface MenuService {

    List<Menu> getAllMenu();

    void simpanMenu(Menu menu);

    void hapusMenu(Integer id);
}