package com.myproject.letstest.repository;

import java.io.InputStream;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.myproject.letstest.controller.model.ManPower;

import jakarta.annotation.PostConstruct;

@Repository
public class ManPowerRepo {

	private List<ManPower> manPowerList;
	
	private final ObjectMapper objectMapper;
	
	public ManPowerRepo(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }
	
	 // Runs automatically after Spring creates the bean
    @PostConstruct
    public void loadUsersFromJson() {
        try {
            InputStream inputStream =
                    getClass().getClassLoader().getResourceAsStream("manPower.json");

            manPowerList = objectMapper.readValue(
                    inputStream,
                    new TypeReference<List<ManPower>>() {}
            );
        } catch (Exception e) {
            throw new RuntimeException("Failed to load users from JSON", e);
        }
    }

	
	public List<ManPower> findAllManPower() {
		return manPowerList;
		
	}
	
	public ManPower getSingleManPower(String mancode) {
		
		Optional<ManPower> contains = manPowerList.stream().filter(manPowerList->manPowerList.getId().equals(mancode)).findFirst();
		System.out.println(contains.get());
		return contains.get();
		
	}
}
