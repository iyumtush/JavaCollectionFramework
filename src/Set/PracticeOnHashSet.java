package Set;

import java.util.HashSet;
import java.util.Set;

public class PracticeOnHashSet {
	public static void main(String[] args) {
		
		Set <Integer> st = new HashSet<>();
		
		System.out.println("\nHashSet doesent preserve "
				+ "\nthe order of insertion or any order");
		
		st.add(10);
		st.add(10);
		st.add(10);
		st.add(20);
		st.add(20);
		st.add(30);
		st.add(40);
		
		System.out.println("\nIn HashSet it "
				+ "\nstore only unique elements : "+st);
		
		Set <Integer> st1 = new HashSet<>();
		
		Set <Integer> st2 = new HashSet<>();
		
		
		st1.add(1);
		st1.add(2);
		st1.add(3);
		st1.add(4);
		st1.add(5);
		
		st2.add(3);
		st2.add(4);
		st2.add(5);
		st2.add(6);
		st2.add(7);
		
		System.out.println("\nThis is the set 1: "+st1);
		System.out.println("\nThis is the set 2: "+st2);
		
		st1.retainAll(st2);
		
		System.out.println("\nThe method retailAll() checks the set1 with another set2 "
				+ "\nand those elements that are present "
				+ "\nin set1 and set2 only those are update in set1  : "+st1);
		
		
		System.out.println("\nThis is the set 1: "+st1);
		System.out.println("\nThis is the set 2: "+st2);
		
		System.out.println("\nThe method containsAll check "
				+ "\nthat set1 containsAll element from set2 or not"
				+ "\nit returns the "
				+ "\nresult in boolean format : "+st1.containsAll(st2));
		
		
		System.out.println("\nThe method containsAll check "
				+ "\nthat set2 containsAll element from set1 or not"
				+ "\nit returns the "
				+ "\nresult in boolean format : "+st2.containsAll(st1));
		
		
		
	}
}
