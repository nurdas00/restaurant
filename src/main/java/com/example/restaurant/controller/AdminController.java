package com.example.restaurant.controller;

import com.example.restaurant.repository.ReservationRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final ReservationRepository reservationRepository;

    public AdminController(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    @GetMapping
    public String adminPage(Model model, @ModelAttribute("message") String message) {
        model.addAttribute("reservations", reservationRepository.findAll());
        model.addAttribute("message", message);
        return "admin";
    }

    @PostMapping("/delete/{id}")
    public String deleteReservation(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        reservationRepository.deleteById(id);
        redirectAttributes.addFlashAttribute("message", "Бронь успешно удалена!");
        return "redirect:/admin";
    }
}
