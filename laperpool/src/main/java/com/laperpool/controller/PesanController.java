package com.laperpool.controller;

import java.math.BigDecimal;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.laperpool.model.Customer;
import com.laperpool.model.Langganan;
import com.laperpool.model.Menu;
import com.laperpool.model.Transaksi;
import com.laperpool.repository.CustomerRepository;
import com.laperpool.repository.LanggananRepository;
import com.laperpool.repository.MenuRepository;
import com.laperpool.repository.TransaksiRepository;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/pesan")
public class PesanController {

    @Autowired
    private MenuRepository menuRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private LanggananRepository langgananRepository;

    @Autowired
    private TransaksiRepository transaksiRepository;

    @GetMapping("/{id}")
    public String formPesan(
            @PathVariable("id") Integer id,
            Model model,
            HttpSession session) {

        String username = (String) session.getAttribute("username");

        if (username == null) {
            return "redirect:/login";
        }

        Optional<Menu> menuOptional = menuRepository.findById(id);
        if (menuOptional.isEmpty()) {
            return "redirect:/menu?error=menuNotFound";
        }

        model.addAttribute("menu", menuOptional.get());
        return "pesan";
    }

    @GetMapping("/sukses")
    public String halamanSukses(
            @RequestParam("wa") String wa,
            HttpSession session,
            Model model) {

        String username = (String) session.getAttribute("username");
        if (username == null) {
            return "redirect:/login";
        }

        model.addAttribute("waLink", wa);
        return "pesanan-sukses";
    }

    @PostMapping("/simpan")
    @Transactional
    public String simpanPesanan(
            @RequestParam("menuId") Integer menuId,
            @RequestParam("durasi") Integer durasi,
            HttpSession session) {

        try {
            String username = (String) session.getAttribute("username");

            if (username == null) {
                return "redirect:/login";
            }

            Optional<Menu> menuOptional = menuRepository.findById(menuId);
            if (menuOptional.isEmpty()) {
                return "redirect:/menu?error=menuNotFound";
            }

            Menu menu = menuOptional.get();

            Customer customer = customerRepository.findByUser_Username(username);
            if (customer == null) {
                return "redirect:/login";
            }

            Langganan langganan = new Langganan();
            langganan.setCustomer(customer);
            langganan.setMenu(menu);
            langganan.setDurasiHari(durasi);
            langganan.setTanggalMulai(LocalDateTime.now());
            langganan.setStatusAktif(true);
            langganan.setStatusLangganan("Aktif");

            Langganan savedLangganan = langgananRepository.save(langganan);
            langgananRepository.flush();

            BigDecimal total = menu.getHargaPerHari()
                    .multiply(BigDecimal.valueOf(durasi));

            Transaksi transaksi = new Transaksi();
            transaksi.setLangganan(savedLangganan);
            transaksi.setTanggalTransaksi(LocalDateTime.now());
            transaksi.setTotalBayar(total);
            transaksi.setStatusPembayaran("MENUNGGU");
            transaksi.setMetodePembayaran("WhatsApp");

            Transaksi savedTransaksi = transaksiRepository.save(transaksi);
            transaksiRepository.flush();

            String pesan = "Halo admin,\n"
                    + "Ada pesanan baru dari LaperPool.\n"
                    + "Username: " + username + "\n"
                    + "Menu: " + menu.getNamaPaket() + "\n"
                    + "Durasi: " + durasi + " hari\n"
                    + "Total Bayar: Rp " + total + "\n"
                    + "ID Transaksi: " + savedTransaksi.getIdTransaksi();

            String encodedPesan = URLEncoder.encode(pesan, StandardCharsets.UTF_8);
            String waLink = "https://wa.me/6285815272805?text=" + encodedPesan;

            return "redirect:/pesan/sukses?wa=" + URLEncoder.encode(waLink, StandardCharsets.UTF_8);

        } catch (Exception e) {
            System.out.println("=== ERROR SAAT SIMPAN PESANAN ===");
            e.printStackTrace();
            return "redirect:/menu?error=saveFailed";
        }
    }
}