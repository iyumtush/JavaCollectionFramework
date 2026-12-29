package List;

import java.util.LinkedList;

public class PracticeOnLinkedList2 
{

	public static void main(String[] args) 
	{
		
		
		System.out.println("***The LinkedList accepts all the methods "
	             + "\nthat are accepted by the ArrayList***");

System.out.println();

		LinkedList <Integer> list = new LinkedList<>();
		
		list.add(6);
		list.add(5);
		list.add(4);
		list.add(7);
		list.add(1);
		
		System.out.println("List before using addFirst() Method : "+list);
		
		System.out.println();
		list.addFirst(8);
		System.out.println("List After using addFirst() "
				+ "\nmethod and added 8 at first : "+list);
		
		System.out.println("---");
		System.out.println("List before using addLast() Method : "+list);
		System.out.println();
		list.addLast(9);
		System.out.println("List after using addLast() "
				+ "\nmethod and added 9 at last : "+list);
		
		System.out.println("---");
		System.out.println("Similiarly we can use removeFirst() and removeLast() methods");
		
		System.out.println("---");
		
		System.out.println("List  : "+list);
		
		System.out.println();
		System.out.println("We can use getFirst() method to access first element from list : : "+list.getFirst());
		
		System.out.println();
		System.out.println("We can use getLast() method to access last element from list : : "+list.getLast());
		
		System.out.println("---");
		System.out.println("Before Polling : "+list);
		System.out.println("\nIn polling it return the head of LinkedList and remove it :"+list.poll());
		System.out.println("\nAfter Polling : "+list);
		
		System.out.println("---");
		System.out.println("\nList : "+list);
		System.out.println("\nIn peek() method it return the head of LinkedList : "+list.peek());
		System.out.println("\nIn peek we also have peekFirst() & peekLast()");
		
		System.out.println("---");
		
		System.out.println("\nList : "+list);	
		list.offer(10);
		System.out.println("\nfList after using offer() "
				+ "\nmethod and added 10 at last : "+list);
		System.out.println("\nIn offer we also have offerFirst() & offerLast()");
		
		
		
	}
}
