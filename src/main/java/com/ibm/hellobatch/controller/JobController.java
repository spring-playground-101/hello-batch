package com.ibm.hellobatch.controller;


import com.ibm.hellobatch.model.Coffee;
import com.ibm.hellobatch.service.CoffeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/jobs")
public class JobController {

    private final CoffeeService coffeeService;

    public JobController(CoffeeService coffeeService) {
        this.coffeeService = coffeeService;
    }

    @PostMapping("/brew")
    public ResponseEntity<List<Coffee>> runBrew(@RequestBody List<Coffee> coffees) throws Exception {
        List<Coffee> brewedCoffees = coffeeService.brewCoffees(coffees);
        return ResponseEntity.ok(brewedCoffees);
    }
}
