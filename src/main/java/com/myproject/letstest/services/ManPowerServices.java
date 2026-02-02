package com.myproject.letstest.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.myproject.letstest.controller.model.ManPower;
import com.myproject.letstest.repository.ManPowerRepo;

@Service
public class ManPowerServices {
	
	private final ManPowerRepo manPowerRepo;

	 public ManPowerServices(ManPowerRepo manPowerRepo) {
        this.manPowerRepo = manPowerRepo;
	 }

    public List<ManPower> getAllManPower() {
        return manPowerRepo.findAllManPower();
    }

    public ManPower singleManPower(String user) {
        return manPowerRepo.getSingleManPower(user);
    }
}
