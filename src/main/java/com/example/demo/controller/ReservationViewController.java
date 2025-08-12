package com.example.demo.controller;

import com.example.demo.model.Reservation;
import com.example.demo.service.ReservationService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/reservations")
public class ReservationViewController {

    private final ReservationService service;

    public ReservationViewController(ReservationService service) {
        this.service = service;
    }


    @GetMapping("/list")
    public String list(Model model) {
        model.addAttribute("reservations", service.getAll());
        return "reservation-list"; // -> templates/reservation-list.html
    }

  
    @GetMapping("/form")
    public String showCreateForm(Model model) {
        model.addAttribute("reservation", new Reservation());
        model.addAttribute("formTitle", "Create Reservation");
        return "reservation-form"; // -> templates/reservation-form.html
    }


    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("reservation") Reservation reservation,
                       BindingResult bindingResult,
                       Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("formTitle", "Create Reservation");
            return "reservation-form";
        }
        service.create(reservation);
        return "redirect:/reservations/list";
    }
}
