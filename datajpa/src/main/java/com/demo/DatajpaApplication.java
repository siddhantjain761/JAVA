package com.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.demo.dto.EmployeeDTO;
import com.demo.service.EmployeeService;

@SpringBootApplication
public class DatajpaApplication {

	public static void main(String[] args) {
		ApplicationContext ctx=(ApplicationContext)SpringApplication.run(DatajpaApplication.class, args);
		EmployeeService service=(EmployeeService) ctx.getBean("employeeService");
		EmployeeDTO dto = new EmployeeDTO();
		dto.setCity("Indore");
		dto.setEmpName("sohil");
		dto.setSalary(100070);
		dto.setEmpid(202215);
		service.addEmployee(dto);
		//service.getEmployee();
		//service.getEmployeeByPagenation();
		
		
		
	}

}
