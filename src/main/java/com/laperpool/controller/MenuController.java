package com.laperpool.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.laperpool.model.Menu;
import com.laperpool.repository.MenuRepository;

@Controller
public class MenuController {

    @Autowired
    private MenuRepository menuRepository;

    @GetMapping("/menu")
    public String menu(Model model) {
        List<Menu> listMenu = menuRepository.findAll();
        model.addAttribute("menus", listMenu);
        return "menu";
    }

    @GetMapping("/menu/tambah")
    public String formTambahMenu(Model model) {
        model.addAttribute("menu", new Menu());
        return "tambah_menu";
    }

    @PostMapping("/menu/simpan")
    public String simpanMenu(Menu menu) {
        menuRepository.save(menu);
        return "redirect:/menu";
    }

   @GetMapping("/menu/hapus/{id}")
public String hapusMenu(@PathVariable Integer id) {
    Menu menu = menuRepository.findById(id).orElse(null);

    if (menu != null) {
        menuRepository.delete(menu);
    }

    return "redirect:/menu";
}
}