package com.thuexe.thuexetulai.controller;

import com.thuexe.thuexetulai.model.Car;
import com.thuexe.thuexetulai.repository.CarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Controller
public class CarController {

    @Autowired
    private CarRepository carRepository;

    @GetMapping("/")
    public String home(Model model) {
        List<Car> cars = carRepository.findAll();
        model.addAttribute("cars", cars);
        return "index";
    }

    @GetMapping("/car/{id}")
    public String carDetail(@PathVariable Long id, Model model) {

        Car car = carRepository.findById(id).orElse(null);

        model.addAttribute("car", car);

        return "car-detail";
    }

    @GetMapping("/car/{id}/hop-dong")
    public String rentalContract(@PathVariable Long id, Model model) {
        Car car = carRepository.findById(id).orElse(null);
        if (car == null) {
            return "redirect:/";
        }
        model.addAttribute("car", car);
        return "rental-contract";
    }
}