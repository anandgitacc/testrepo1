package org.javaclass;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

public class CollectionsCl {
	
	// List, Set, Map
	
	//  Interface        Class
	// Collections and Collection
	
	// 1st -> List -> index based, allows duplicate, follows insertion order
	
	public static void main(String[] args) {
		List<Integer> li1 = new ArrayList<Integer>();
		// List<Integer> li1 = new LinkedList<Integer>();
		li1.add(10); // 0
		li1.add(20);
		li1.add(30);
		li1.add(10);
		li1.add(40);
		li1.add(50);
		li1.add(10);
		System.out.println(li1);
		
		Integer integer = li1.get(5);
		System.out.println(integer);
		// other methods -> remove, add, elements loop print
		
		// Set -> value based, it is not a index based, never allow duplicates
		Set<Integer> se1 = new LinkedHashSet<Integer>();
		// LinkedHashSet, HashSet, TreeSet
		se1.add(11);
		se1.add(22);
		se1.add(33);
		se1.add(11);
		se1.add(44);
		se1.add(55);
		se1.add(11);
		System.out.println(se1);
		
		Set<Integer> se2 = new TreeSet<Integer>();
		// LinkedHashSet, HashSet, TreeSet
		se2.add(55);
		se2.add(44);
		se2.add(33);
		se2.add(22);
		se2.add(18);
		se2.add(12);
		se2.add(7);
		System.out.println(se2);
		
		// index based methods will not work in set, valued based methods alone will work
		// index based loop will not workout, foreach only will work out
		
		// Map -> key and value pair combination
		// taking value for the respective key we are using Map
		Map<Integer, String> mp1 = new LinkedHashMap<Integer, String>();
		mp1.put(10, "java");
		mp1.put(20, "selenium");
		mp1.put(30, "java");
		mp1.put(10, "java");
		mp1.put(40, "api");
		mp1.put(50, "framework");
		mp1.put(10, "manual");
		System.out.println(mp1);
		
		// method -> values(), getKey(), entrySet() -> forech
		
		//Collection<Integer> cl1 = new ArrayList<>();
		
		// diff between collection and collections
		// Interface
		Collection<Integer> cl1 = new ArrayList<Integer>();
		cl1.add(10);
		cl1.add(20);
		cl1.add(30);
		cl1.add(40);
		cl1.add(50);
		cl1.add(60);
		
		// Class
		Collections.reverse(li1);
		System.out.println(li1);
		Collections.sort(li1);
		System.out.println(li1);
		
		List<Integer> li2 = new ArrayList<Integer>(cl1);
		Collections.sort(li2);
		System.out.println(li2);
		Collections.reverse(li2);
		System.out.println(li2);
		
		List<String> tnDist = Arrays.asList("Chennai","Salem","Coimbatore","Trichy");
		List<String> blrDist = Arrays.asList("Bellary","Udupi","Begalkote");
		
		Map<String, List<String>> mpstate = new HashMap<String, List<String>>();
		mpstate.put("tamilnadu", tnDist);
		mpstate.put("banglore", blrDist);
		
		List<String> list = mpstate.get("tamilnadu");
		System.out.println(list);
		
		String string = mpstate.get("tamilnadu").get(1);
		System.out.println(string);
		
		// ecom -> customerid then respective orders (asce, des)
		// banking -> customerid then respective transaction list (a, d)
		// healthcare -> patientid then respective patient treatment / test list
	}
	
	
	

}
