package com.laperpool.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.laperpool.model.Customer;
import com.laperpool.model.Transaksi;
import com.laperpool.repository.CustomerRepository;
import com.laperpool.repository.TransaksiRepository;

import jakarta.servlet.http.HttpSession;

@Controller
public class HistoryController {

    @Autowired
    private TransaksiRepository transaksiRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @GetMapping("/history")
    public String historyPage(HttpSession session, Model model) {
        String username = (String) session.getAttribute("username");

        if (username == null) {
            return "redirect:/login";
        }

        Customer customer = customerRepository.findByUser_Username(username);

        if (customer == null) {
            return "redirect:/login";
        }

        List<Transaksi> historyList = transaksiRepository.findByLangganan_Customer(customer);
        model.addAttribute("historyList", historyList);

        return "history";
    }
}