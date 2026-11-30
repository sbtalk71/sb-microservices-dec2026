package com.demo.spring.entities;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table(name="MYEMP")
public class Emp {
@Id
@Column("EMPNO")
private Integer empNo;

@Column("NAME")
private String empName;

@Column("ADDRESS")
private String city;

private Double salary;

public Emp() {

}

public Emp(Integer empNo, String empName, String city, Double salary) {
	this.empNo = empNo;
	this.empName = empName;
	this.city = city;
	this.salary = salary;
}

public Integer getEmpNo() {
	return empNo;
}

public void setEmpNo(Integer empNo) {
	this.empNo = empNo;
}

public String getEmpName() {
	return empName;
}

public void setEmpName(String empName) {
	this.empName = empName;
}

public String getCity() {
	return city;
}

public void setCity(String city) {
	this.city = city;
}

public Double getSalary() {
	return salary;
}

public void setSalary(Double salary) {
	this.salary = salary;
}

@Override
public String toString() {
	return "Emp [empNo=" + empNo + ", empName=" + empName + ", city=" + city + ", salary=" + salary + "]";
}


}
