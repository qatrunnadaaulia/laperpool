package com.laperpool.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.laperpool.model.Menu;
import com.laperpool.model.Transaksi;
import com.laperpool.repository.MenuRepository;
import com.laperpool.repository.TransaksiRepository;

import jakarta.servlet.http.HttpSession;

@Controller
public class AdminController {

    @Autowired
    private MenuRepository menuRepository;

    @Autowired
    private TransaksiRepository transaksiRepository;

    @GetMapping("/admin")
    public String adminPage(HttpSession session, Model model) {
        String role = (String) session.getAttribute("role");
        if (role == null || !role.equals("ADMIN")) {
            return "redirect:/";
        }

        model.addAttribute("username", session.getAttribute("username"));
        return "admin";
    }

    @GetMapping("/admin/menu/tambah")
    public String tambahMenuPage(HttpSession session) {
        String role = (String) session.getAttribute("role");
        if (role == null || !role.equals("ADMIN")) {
            return "redirect:/";
        }
        return "tambah-menu";
    }

    @PostMapping("/admin/menu/simpan")
    public String simpanMenu(@ModelAttribute Menu menu, HttpSession session) {
        String role = (String) session.getAttribute("role");
        if (role == null || !role.equals("ADMIN")) {
            return "redirect:/";
        }

        menuRepository.save(menu);
        return "redirect:/admin/menu/hapus";
    }

    @GetMapping("/admin/menu/hapus")
    public String hapusMenuPage(HttpSession session, Model model) {
        String role = (String) session.getAttribute("role");
        if (role == null || !role.equals("ADMIN")) {
            return "redirect:/";
        }

        model.addAttribute("menus", menuRepository.findAll());
        return "hapus-menu";
    }

    @GetMapping("/admin/menu/delete/{id}")
    public String deleteMenu(@PathVariable Integer id, HttpSession session) {
        String role = (String) session.getAttribute("role");
        if (role == null || !role.equals("ADMIN")) {
            return "redirect:/";
        }

        menuRepository.deleteById(id);
        return "redirect:/admin/menu/hapus";
    }

    @GetMapping("/admin/pesanan")
    public String pesananAdmin(HttpSession session, Model model) {
        String role = (String) session.getAttribute("role");
        if (role == null || !role.equals("ADMIN")) {
            return "redirect:/";
        }

        model.addAttribute("transaksi", transaksiRepository.findAll());
        return "pesanan-admin";
    }

    @GetMapping("/admin/pesanan/validasi/{id}")
    public String validasiPesanan(@PathVariable Integer id, HttpSession session) {
        String role = (String) session.getAttribute("role");
        if (role == null || !role.equals("ADMIN")) {
            return "redirect:/";
        }

        Transaksi transaksi = transaksiRepository.findById(id).orElse(null);

        if (transaksi != null) {
            transaksi.setStatusPembayaran("LUNAS");
            transaksiRepository.save(transaksi);
        }

        return "redirect:/admin/pesanan";
    }
}