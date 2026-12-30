package Set;

import java.util.HashSet;
import java.util.Set;

public class HashSetForStudent {
	public static void main(String[] args) {
		
		Set <Student> set = new HashSet<>();
		
		Student s1 = new Student("Tushar" , 400);
		Student s2 = new Student("Tushar" , 400);
		Student s3 = new Student("Tushar" , 400);
		
		set.add(s1);
		set.add(s2);
		set.add(s3);
		
		System.out.println(set);
		
		
	}
}