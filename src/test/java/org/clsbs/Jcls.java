package org.clsbs;

import static org.testng.Assert.assertEquals;

import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Test;

public class Jcls {
	
	@BeforeClass
	public static void test_1() {
		System.out.println("beforeclass");
	}
	
	@AfterClass
	public static void test_2() {
		System.out.println("afterclass");
	}
	
	@Test
	public void test_3() {
		System.out.println("testmethod");
	}
	
	

}
