package com.example.demo.service.implementation;

import com.example.demo.service.ParcelCostService;
import com.example.demo.utilities.ParcelUtil;
import org.springframework.stereotype.Service;

@Service
public class ParcelCostServiceImpl implements ParcelCostService {
    @Override
    public Double computeCost(Double length, Double width, Double height) {
        ParcelUtil.validateParcelParameters(length, width, height);

        double volume = ParcelUtil.computeVolume(length, width, height);

        double multiplier = ParcelUtil.getMultiplier(volume);

        return volume * multiplier;
    }
}
