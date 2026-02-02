package com.myproject.letstest.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.myproject.letstest.controller.model.ManPower;
import com.myproject.letstest.services.ManPowerServices;

@RestController
@RequestMapping("/manpower")
public class MyController {
	
	@Autowired
	ManPowerServices manPowerServices;
	
//	 public MyController(ManPowerServices manPowerServices) {
//        this.manPowerServices = manPowerServices;
//    }
	 
	@GetMapping("/getAllManpower")
	public List<ManPower> GetManPowerData () {
		return  manPowerServices.getAllManPower();
	}
	
	@GetMapping("/getManpower/{id}") //pathvariable --> /getManpower/name
	public ManPower GetManPowerDataViaPathParam(@PathVariable String id) {
		return manPowerServices.singleManPower(id);
	}
	
	@GetMapping("/getManpower") //pathvariable --> /getManpower?name=
	public ManPower GetManPowerDataRequestParam (@RequestParam String id) {
		return manPowerServices.singleManPower(id);
	}
}
