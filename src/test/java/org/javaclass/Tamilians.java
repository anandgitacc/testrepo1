package org.javaclass;

public class Tamilians extends Indians {

	@Override
	void food() {
		System.out.println("breakfast idly");
	}

	@Override
	void culture() {
		System.out.println("south culture");
	}
	
	private void festival() {
		System.out.println("festival");
	}
	
	public static void main(String[] args) {
		Tamilians t = new Tamilians();
		t.festival();
		t.food();
		t.culture();
		t.pancard();
	}
	
	

}
