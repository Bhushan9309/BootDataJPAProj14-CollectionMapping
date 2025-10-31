package com.nt.runners;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.entity.Employee;
import com.nt.service.IEmployeeMgmtService;
@Component
public class CollectionMappingTestRunner implements CommandLineRunner {
     @Autowired
     private IEmployeeMgmtService empService;
     
	
	@Override
	public void run(String... args) throws Exception {
		try {
			Employee emp = new Employee("Vijay Pawar", "Nandurbar", 
					                                          List.of("Vinod","Ajoy","Bharat"), 
					                                          Set.of(999999934L,8888888L,7777777L),
					                                          Map.of("Aadhar","454545","PAN","GRMPP9189N","Voter ID","45491348"));
			String msg=empService.registerEmployee(emp);
			System.out.println(msg);
		} catch (Exception e) {
			e.printStackTrace();
		}
		try {
			empService.showEmployees().forEach(System.out::println);
		} catch (Exception e) {
		   e.printStackTrace();
		}

	}

}
