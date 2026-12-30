package Set;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class PracticeOnTreeSet {

	public static void main(String[] args) {

		Set <Integer> set = new TreeSet<>();
		
		System.out.println("\nTreeSet preserve "
				+ "\nthe order of insertion or any order"
				+ "\nand runs all methods that are accepted by HashSet");
		
		set.add(10);
		set.add(10);
		set.add(10);
		set.add(20);
		set.add(20);
		set.add(30);
		set.add(40);
		
		System.out.println("\nIn HashSet it "
				+ "\nstore only unique elements : "+set);
		
		Set <Integer> set1 = new TreeSet<>();
		
		Set <Integer> set2 = new TreeSet<>();
		
		
		set1.add(1);
		set1.add(2);
		set1.add(3);
		set1.add(4);
		set1.add(5);
		
		set2.add(3);
		set2.add(4);
		set2.add(5);
		set2.add(6);
		set2.add(7);
		
		System.out.println("\nThis is the set 1: "+set1);
		System.out.println("\nThis is the set 2: "+set2);
		
		set1.retainAll(set2);
		
		System.out.println("\nThe method retailAll() checks the set1 with another set2 "
				+ "\nand those elements that are present "
				+ "\nin set1 and set2 only those are update in set1  : "+set1);
		
		
		System.out.println("\nThis is the set 1: "+set1);
		System.out.println("\nThis is the set 2: "+set2);
		
		System.out.println("\nThe method containsAll check "
				+ "\nthat set1 containsAll element from set2 or not"
				+ "\nit returns the "
				+ "\nresult in boolean format : "+set1.containsAll(set2));
		
		
		System.out.println("\nThe method containsAll check "
				+ "\nthat set2 containsAll element from set1 or not"
				+ "\nit returns the "
				+ "\nresult in boolean format : "+set2.containsAll(set1));
		
	}

}
