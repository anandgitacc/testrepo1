package org.javaclass;

public class Hdfc implements Rbi, WorldBank {

	@Override
	public void loan() {
		System.out.println("");
	}

	@Override
	public void deposit() {
		// TODO Auto-generated method stub
		
	}
	
	public static void main(String[] args) {
		Hdfc hd = new Hdfc();
		hd.loan();
		hd.deposit();
	}

	@Override
	public void reserve() {
		// TODO Auto-generated method stub
		
	}

}
