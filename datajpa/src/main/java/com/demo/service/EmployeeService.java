package com.demo.service;

import java.awt.print.Pageable;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.demo.dto.EmployeeDTO;
import com.demo.entity.Employee;
import com.demo.repository.EmployeeRepository;

 


@Service
@Transactional
public class EmployeeService {
	@Autowired
	EmployeeRepository repo;
	public void addEmployee(EmployeeDTO dto) {
		Employee entity=new Employee();
		entity.setCity(dto.getCity());
		entity.setEmpId( dto.getEmpid());
		entity.setSalary(dto.getSalary());
		entity.setEmpName(dto.getEmpName());
		repo.save(entity);
		System.out.println("record inserted");
	}
	public void getEmployee() {
		System.out.println("show record");
//		List<Employee> list=repo.findAll();
		//List<Employee> list=repo.findByCity("banglore");
		//list.stream().forEach(System.out::println);
		
//		List<Employee> list=repo.findByCityAndSalaryGreaterThan("banglore", 50000);
//		list.stream().forEach(System.out::println);
		
//		List<Employee> list=repo.findEmployee("banglore", 50000);
//		list.stream().forEach(System.out::println);
		
//		List<Integer> list=repo.findEmployeeId(35000, 50000);
//		for(Integer integer:list) {
//			System.out.println(integer);
//		
//		List<Object[]> list=repo.findEmployee1(35000, 50000);
//		for(Object[] objects:list) {
//			System.out.println(objects[0]);
//			System.out.println(objects[1]);
//			}
//		
		 repo.updateEmployee(1000);
		 System.out.println("salary updated");;
}
	public void getEmployeeByPagenation() {
		int pc=(int)repo.count()/3;
		for(int i=0 ;i<=pc;i++) {
			PageRequest p=PageRequest.of(i,3,Sort.by("empName"));
			Page<Employee> empPages=repo.findAll(p);
			List<Employee> emplist=empPages.getContent();
			System.out.println("PageNumber:"+empPages.getNumber()); 
			emplist.stream().forEach(System.out::println);
			
			
			
			
			
			
		}
				
		
	}
	
	 
	

}
