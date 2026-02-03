package org.testngtest;

import org.testng.annotations.Test;

public class GroupClass {
	
	@Test(groups = "Smoke")
	private void test_1() {
		System.out.println("GroupClass test_1 Smoke");
	}
	
	@Test(groups = "Sanity")
	private void test_2() {
		System.out.println("GroupClass test_2 Sanity");
	}
	
	@Test(groups = "Smoke")
	private void test_3() {
		System.out.println("GroupClass test_3 Smoke");
	}
	
	@Test(groups = "Regression")
	private void test_4() {
		System.out.println("GroupClass test_4 Regression");
	}
	
	
	@Test(groups = "Regression")
	private void test_5() {
		System.out.println("GroupClass test_5 Regression");
	}

}
