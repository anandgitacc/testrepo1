package org.javaclass;

public class SingletonClass {
	// instance for class
	public static SingletonClass oneObject;
	
	// simple method
	public static SingletonClass getInstance() {
		if (oneObject==null) {
			System.out.println("before object : "+(System.identityHashCode(oneObject)));
			oneObject = new SingletonClass();
			System.out.println("after object : "+(System.identityHashCode(oneObject)));
		}
		return oneObject;
	}
	
	private void anotherMethod() {
		System.out.println("another method in the class");
	}
	
	public static void main(String[] args) {
		SingletonClass instance = getInstance();
		System.out.println(System.identityHashCode(instance));
		instance.anotherMethod();
		SingletonClass instance2 = getInstance();
		System.out.println(System.identityHashCode(instance2));
		
	}

}
