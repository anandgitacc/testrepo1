package org.javaclass;

public class ConstructorEmp {
	
	// default / non-parameterized const
	public ConstructorEmp() {
		this("anand", 101);
		System.out.println("default contstructor");
	}
	
	public ConstructorEmp(String name, int id) {
		System.out.println("para contstructor : "+name);
		System.out.println("para contstructor : "+id);
	}
	
	public static void main(String[] args) {
		ConstructorEmp con = new ConstructorEmp();
	}
	
	
	
	

}
