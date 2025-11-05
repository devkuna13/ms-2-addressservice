package com.ms.address.service;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ms.address.dto.AddressDto;
import com.ms.address.repo.AddressRepo;

@Service
public class AddressService {
	
	
	@Autowired
	private AddressRepo addressRepo;
	@Autowired
	private ModelMapper modelMapper;
	public AddressDto getAddressViaEmpId(int empId)
	{
		return modelMapper.map(addressRepo.findAddressByEmployeeId(empId), AddressDto.class);
		 
	}

}
