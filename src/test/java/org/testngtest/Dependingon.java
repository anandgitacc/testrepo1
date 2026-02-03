package org.testngtest;

import org.testng.annotations.Test;

public class Dependingon {
	
	// depending on methods
	
	@Test(groups = "Reg", dependsOnGroups = "Sanity")
	private void test_1() {
		System.out.println("Dependingon test_1 Reg");
	}
	
	@Test(groups = "Sanity", dependsOnGroups = "Smoke")
	private void test_2() {
		System.out.println("Dependingon test_2 Sanity");
	}
	
	@Test(groups = "Smoke")
	private void test_3() {
		System.out.println("Dependingon test_3 Smoke");
	}

}
