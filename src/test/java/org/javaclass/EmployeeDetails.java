package org.javaclass;

public class EmployeeDetails {
	
	private void employee() {
		System.out.println("employee details : ");
	}
	
	private void employee(String empName, int empId, float empSalary) {
		System.out.println("employee name : "+empName);
		System.out.println("employee id : "+empId);
		System.out.println("employee salary : "+empSalary);
	}
	
	private void employee(int empId, String empName, float empSalary) {
		System.out.println("employee id : "+empId);
		System.out.println("employee name : "+empName);
		System.out.println("employee salary : "+empSalary);
	}
	
	public static void main(String[] args) {
		EmployeeDetails epd = new EmployeeDetails();
		epd.employee();
		epd.employee(0, null, 0);
	}
	

}
