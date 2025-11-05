package com.ms.address.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.ms.address.dto.AddressDto;
import com.ms.address.service.AddressService;

@RestController
public class AddressController {
	
	@Autowired
	private AddressService addressService;
	
	@GetMapping("/address/{empID}")
	public ResponseEntity<AddressDto> getAddressbyEmpId( @PathVariable int empID)
	{
		
		AddressDto addressdto = addressService.getAddressViaEmpId(empID);
//		
		return ResponseEntity.status(HttpStatus.OK).body(addressdto);
	}

}
