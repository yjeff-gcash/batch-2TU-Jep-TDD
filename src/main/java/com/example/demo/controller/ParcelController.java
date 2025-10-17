package com.example.demo.controller;

import com.example.demo.service.ParcelCostService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/parcel-cost-api")
public class ParcelController {

    private final ParcelCostService parcelCostService;

    public ParcelController(ParcelCostService parcelCostService) {
        this.parcelCostService = parcelCostService;
    }

    @GetMapping("/v1")
    public double getParcelCost(
            @RequestParam(name = "l", required = false) Double length,
            @RequestParam(name = "w", required = false) Double width,
            @RequestParam(name = "h", required = false) Double height) {

        return parcelCostService.computeCost(length, width, height);
    }
}