package com.api.consume.dto;

import java.math.BigDecimal;

public class Employee {

	 private Long id;

	    private String aadhaar_id;
	    private Integer emp_code;
	    private BigDecimal mobile;
	    private String emp_name;
	    private String designation;
	    private String firstName;
	    private String lastName;
	    private String email;
	    private String department;
	    private Double salary;
	    private String status;
		
		public Employee(String aadhaar_id, String emp_name) {
			super();
			this.aadhaar_id = aadhaar_id;
			this.emp_name = emp_name;
		}
		public Long getId() {
			return id;
		}
		public void setId(Long id) {
			this.id = id;
		}
		public String getAadhaar_id() {
			return aadhaar_id;
		}
		public void setAadhaar_id(String aadhaar_id) {
			this.aadhaar_id = aadhaar_id;
		}
		public Integer getEmp_code() {
			return emp_code;
		}
		public void setEmp_code(Integer emp_code) {
			this.emp_code = emp_code;
		}
		public BigDecimal getMobile() {
			return mobile;
		}
		public void setMobile(BigDecimal mobile) {
			this.mobile = mobile;
		}
		public String getEmp_name() {
			return emp_name;
		}
		public void setEmp_name(String emp_name) {
			this.emp_name = emp_name;
		}
		public String getDesignation() {
			return designation;
		}
		public void setDesignation(String designation) {
			this.designation = designation;
		}
		public String getFirstName() {
			return firstName;
		}
		public void setFirstName(String firstName) {
			this.firstName = firstName;
		}
		public String getLastName() {
			return lastName;
		}
		public void setLastName(String lastName) {
			this.lastName = lastName;
		}
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
		public String getDepartment() {
			return department;
		}
		public void setDepartment(String department) {
			this.department = department;
		}
		public Double getSalary() {
			return salary;
		}
		public void setSalary(Double salary) {
			this.salary = salary;
		}
		public String getStatus() {
			return status;
		}
		public void setStatus(String status) {
			this.status = status;
		}
		@Override
		public String toString() {
			return "Employeemodelclass [id=" + id + ", aadhaar_id=" + aadhaar_id + ", emp_code=" + emp_code
					+ ", mobile=" + mobile + ", emp_name=" + emp_name + ", designation=" + designation + ", firstName="
					+ firstName + ", lastName=" + lastName + ", email=" + email + ", department=" + department
					+ ", salary=" + salary + ", status=" + status + "]";
		}
	    
}
