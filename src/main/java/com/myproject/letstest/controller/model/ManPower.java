package com.myproject.letstest.controller.model;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ManPower {
	
	String name;
	String companyName;
	String id;
	String area;

}
