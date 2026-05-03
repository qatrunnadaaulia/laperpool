package com.laperpool.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.laperpool.model.Customer;
import com.laperpool.model.User;
import com.laperpool.repository.CustomerRepository;
import com.laperpool.repository.UserRepository;

import jakarta.servlet.http.HttpSession;

@Controller
public class LoginController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String prosesLogin(
            @RequestParam String username,
            @RequestParam String password,
            HttpSession session,
            Model model
    ) {
        Optional<User> userOptional = userRepository.findByUsername(username);

        if (userOptional.isPresent()) {
            User user = userOptional.get();

            if (user.getPassword().equals(password)) {
                session.setAttribute("username", user.getUsername());
                session.setAttribute("role", user.getRole());
                return "redirect:/";
            }
        }

        model.addAttribute("error", "Username atau password salah");
        return "login";
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/register")
    public String prosesRegister(
            @RequestParam String username,
            @RequestParam String password,
            Model model
    ) {
        try { //exception handling
            Optional<User> userLama = userRepository.findByUsername(username);

            if (userLama.isPresent()) {
                model.addAttribute("error", "Username sudah dipakai");
                return "register";
            }

            User userBaru = new User();
            userBaru.setUsername(username);
            userBaru.setPassword(password);
            userBaru.setRole("USER");
            userRepository.save(userBaru);

            Customer customerBaru = new Customer();
            customerBaru.setUser(userBaru);
            customerBaru.setUsername(username);
            customerBaru.setNama(username);
            customerBaru.setNoHp("");
            customerBaru.setAlamat("");
            customerBaru.setStatus("aktif");
            customerRepository.save(customerBaru);

            model.addAttribute("success", "Akun berhasil dibuat, silakan login");
            return "login";

        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("error", "Register gagal: " + e.getMessage());
            return "register";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}