package com.ms.address.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.ms.address.entity.AddressEntity;

public interface AddressRepo extends JpaRepository<AddressEntity, Integer> {
	
	//finding a address based on the employee Id
	@Query(nativeQuery = true,value = "SELECT ea.id,ea.lane1,ea.lane2,ea.state,ea.zip FROM microservices.address ea join microservices.employee e on ea.employee_id=e.id where ea.employee_id=:employeeId")
	public AddressEntity findAddressByEmployeeId(@Param("employeeId") int employeeId);
	// so the string inside the pram will use as the quary dynamic value and the String employeeId is when we gonna call the method and pass the argument
	

}
