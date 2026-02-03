package org.javaclass;

public class BankingService extends Banking {
	
	public static void main(String[] args) {
		
		BankingService bs = new BankingService();
		
		bs.setUserid(101);
		bs.setPassword("anand@123");
		bs.setBalance(75532.76f);
		
		int userid = bs.getUserid();
		String password = bs.getPassword();
		float balance = bs.getBalance();
		System.out.println(userid);
		System.out.println(password);
		System.out.println(balance);
		
		
		
	}

}
