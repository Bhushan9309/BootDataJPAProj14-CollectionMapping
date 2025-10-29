package com.nt.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.Employee;
import com.nt.repository.IEmployeeRepository;
@Service
public class EmployeeMgmtServiceImpl implements IEmployeeMgmtService {
     @Autowired
     private IEmployeeRepository empRepo;
	@Override
	public String registerEmployee(Employee emp) {
		//use repository
		int idVal=empRepo.save(emp).getEmpno();
		return "Employee is saved with id Value :: ==> "+idVal;
	}

}
