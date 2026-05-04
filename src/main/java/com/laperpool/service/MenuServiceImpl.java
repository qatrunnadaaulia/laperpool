package com.laperpool.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.laperpool.model.Menu;
import com.laperpool.repository.MenuRepository;

@Service
public class MenuServiceImpl implements MenuService {

    private MenuRepository menuRepository;

    public MenuServiceImpl() {
    }

    @Autowired
    public MenuServiceImpl(MenuRepository menuRepository) {
        this.menuRepository = menuRepository;
    }

    @Override
    public List<Menu> getAllMenu() {
        return menuRepository.findAll();
    }

    @Override
    public void simpanMenu(Menu menu) {
        menuRepository.save(menu);
    }

    // Overloading
    public void simpanMenu(Menu menu, String pesan) {
        System.out.println(pesan);
        menuRepository.save(menu);
    }

    @Override
    public void hapusMenu(Integer id) {
        Menu menu = menuRepository.findById(id).orElse(null);

        if (menu != null) {
            menuRepository.delete(menu);
        }
    }
}