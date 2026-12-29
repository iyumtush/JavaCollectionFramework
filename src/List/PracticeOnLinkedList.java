package List;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;

public class PracticeOnLinkedList 
{
 public static void main(String[] args) 
 {
	 
	 System.out.println("***The LinkedList accepts all the methods "
	 		             + "\nthat are accepted by the ArrayList***");
	 
	 System.out.println();
	 
	LinkedList<Integer> list1 = new LinkedList<>();
		
		list1.add(1); //add(). Used to add elements
		list1.add(2);
		list1.add(3);
		list1.add(4);
		list1.add(5);
		
		System.out.println("List1 element : "+list1);
		System.out.println();

		
		list1.remove(2);     //remove() used to remove the element from there index
		System.out.println(list1+"removed element at index 2 "
				+ "\nfrom list1 using remove().");
		System.out.println();

		
		
		LinkedList<Integer> list2 = new LinkedList<>();

		
		list2.add(6);
		list2.add(7);
		list2.add(8);
		list2.add(9);
		list2.add(10);
		System.out.println("List2 element : "+list2);
		System.out.println();
		list1.addAll(list2);   //addAll(). used to add elements from one list to another
		System.out.println("Added elements from list2 to list1 using addAll() : \n"+list1);
		System.out.println();

		//size(). used to show the size of list
		System.out.println("Now size of list1 is :  "+list1.size()+" it is calculated by size() method");
		System.out.println();

		
		//to access random element from the list using its index
		System.out.println("lets access element at index 5 using get() method : "+list1.get(5));
		
		System.out.println();

		//contains(). used to check whether the element is present in the list or not
		System.out.println("Now lets check our list1 "
				+ "\ncontains element 3 or not using contains() : "+list1.contains(3));
		
		System.out.println();

		//iterator can Traverse the list and if next element is present it prints the element untill there is next element in the list.
		Iterator <Integer> iterator =list1.iterator();
		
		while(iterator.hasNext())
		{
			System.out.println("Element : "+iterator.next());
		}
		
		System.out.println();
		System.out.println("removed all elements from list2 using removeAll() method : "+list2.removeAll(list2));
		System.out.println("List 2 : "+list2);
		
		System.out.println("Before set any new element at any index:\n"+list1);
		System.out.println();
		list1.set(2, 3);
		System.out.println("After setting element '3' at index '4' : \n"+list1);
		
		//toArray converts the list to array 
		Object[] arr = list1.toArray();
		
		System.out.println();
		System.out.println("Now the list become array : ");
		for(Object obj : arr)
		{
			System.out.println(obj);
		}
		
		System.out.println("Array Size :"+arr.length);
		
		LinkedList<Integer> list3 = new LinkedList<>();
		
		list3.add(11);
		list3.add(7);
		list3.add(1);
		list3.add(3);
		list3.add(2);
		
		System.out.println();
		
		System.out.println("new unsorted list 3 :"+list3);
		
		Collections.sort(list3); // To sort the list in ascending order
		
		System.out.println("After adding sorting method(sort()): "+list3);
		
		
		Collections.reverse(list3); // Sort the list then reverse it to get descending order
		
		System.out.println("The list 3 in descending order: "+list3);
		
		System.out.println(list1.clone()); // it clone the list as it is
		
		
		
		 System.out.println();
		System.out.println("The isEmpty() method shows is "
				+ "\nthe list 3 is Empty or not in True or false : "+list3.isEmpty());
		 System.out.println();

		System.out.println("The isEmpty() method shows is "
				+ "\nthe list 2 is Empty or not in True or false : "+list2.isEmpty());
		
		System.out.println();
		System.out.println("indexOf() method shows the "
				+ "\nindex of specified element , lets check element '3' index : "+list3.indexOf(3));
		System.out.println();
		list3.add(2);
		list3.add(1);
		list3.add(2);
		
		System.out.println("Entire List 3 : "+list3);
		
		System.out.println();
		System.out.println("The lastIndexOf() method give the index of last occurance of "
				+ "\nthe specified element eg.'1'  : "+list3.lastIndexOf(1));
 }
}















