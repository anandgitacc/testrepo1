package org.javaclass;

public class SbiBank extends RbiBank {
	
	
	public void loan() {
		System.out.println("loan : 2026 % 6");
//		super.loan();
	}
	
	@Override
	public void deposit() {
		System.out.println("deposit : 2026 % 7");
		super.deposit();
	}
	
	public static void main(String[] args) {
		SbiBank sbi = new SbiBank();
		sbi.loan();
		
	}

}
