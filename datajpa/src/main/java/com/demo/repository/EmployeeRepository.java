package com.demo.repository;

import java.util.List;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.demo.entity.Employee;
 
public interface EmployeeRepository extends JpaRepository<Employee,Integer>{
	public List<Employee> findByCity(String city);
	public List<Employee> findByCityAndSalaryGreaterThan(String city,Integer salary);
	
	@Query("select e from Employee e where e.city=?1 AND e.salary>?2")
	public List<Employee> findEmployee(String city,Integer salary);
	
	@Query("select e.empId from Employee e where e.salary between ?1 And ?2 ")
	public List<Integer> findEmployeeId(int i,int j);
	
	@Query("select empId,empName from Employee where salary between ?1 And ?2")
	public List<Object[]> findEmployee1(int a,int b);
	
	@Modifying
	@Query("update Employee SET salary=salary+:inc")
	public Integer updateEmployee(int inc);
	
	 
		
	}

 
