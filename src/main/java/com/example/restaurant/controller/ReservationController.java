package com.example.restaurant.controller;

import com.example.restaurant.entity.Reservation;
import com.example.restaurant.entity.Table;
import com.example.restaurant.repository.ReservationRepository;
import com.example.restaurant.repository.TableRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ReservationController {

    private final ReservationRepository reservationRepo;
    private final TableRepository tableRepo;

    public ReservationController(ReservationRepository r, TableRepository t) {
        this.reservationRepo = r;
        this.tableRepo = t;
    }

    @PostConstruct
    public void initTables() {
        if (tableRepo.count() == 0) {
            tableRepo.save(new Table(1, 2));
            tableRepo.save(new Table(2, 2));
            tableRepo.save(new Table(3, 4));
            tableRepo.save(new Table(4, 4));
            tableRepo.save(new Table(5, 6));
        }
    }

    @GetMapping("/reserve")
    public String index(Model model) {
        model.addAttribute("reservation", new Reservation());
        model.addAttribute("tables", tableRepo.findAll());
        return "reserve";
    }

    @PostMapping("/reserve")
    public String reserve(@ModelAttribute Reservation reservation, Model model) {

        Table table = tableRepo
                .findById(reservation.getTableNumber())
                .orElse(null);

        if (table == null) {
            model.addAttribute("error", "Table not found");
            model.addAttribute("tables", tableRepo.findAll());
            return "reserve";
        }

        if (reservation.getGuests() > table.getSeats()) {
            model.addAttribute(
                    "error",
                    "Количество гостей больше чем размер стола: " + table.getSeats()
            );
            model.addAttribute("tables", tableRepo.findAll());
            return "reserve";
        }

        boolean busy = reservationRepo.existsByTableNumberAndDateAndTime(
                reservation.getTableNumber(),
                reservation.getDate(),
                reservation.getTime()
        );

        if (busy) {
            model.addAttribute("error", "Стол уже забронирован!");
            model.addAttribute("tables", tableRepo.findAll());
            return "reserve";
        }

        reservationRepo.save(reservation);
        return "success";
    }
}
