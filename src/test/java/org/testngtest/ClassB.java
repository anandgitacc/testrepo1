package org.testngtest;

import org.testng.annotations.Test;

public class ClassB {
	
	// priority
	
	@Test(priority = 5, invocationCount = 3)
	private void test_1() {
		System.out.println("ClassB test_1 (priority = 5)");
	}
	
	@Test(priority = 100, enabled = false)
	private void test_2() {
		System.out.println("ClassB test_2 (priority = 100)");
	}
	
	@Test(priority = -67)
	private void test_3() {
		System.out.println("ClassB test_3 (priority = -67)");
	}
	
	@Test
	private void test_4() {
		System.out.println("ClassB test_4");
	}

}
