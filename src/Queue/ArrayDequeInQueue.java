package Queue;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Queue;

public class ArrayDequeInQueue 
{
    public static void main(String[] args) 
      {
    	  Deque <Integer> dqarr = new ArrayDeque<>();
    	 
    	  dqarr.offer(10);
    	  dqarr.offer(20);
    	  dqarr.offer(30);
    	  dqarr.offer(40);
    	  dqarr.offer(50);
    	 
    	 System.out.println(dqarr);
    	 // If i want to access the method addLast or addFirst
    	 // we have to change the Queue to Deque.
    	 
    	 dqarr.addFirst(1);
    	 dqarr.addLast(100);
    	 
    	 System.out.println("\nWe are able to add element at "
    	 		+ "\nfirst and last postions"
    	 		+ "\nusing deque methods : "+dqarr);
    	 
    	 dqarr.pollFirst();
    	 dqarr.pollLast();
    	 
    	 System.out.println("\nWe are able to remove element from "
     	 		+ "\nfirst and last postions"
     	 		+ "\nusing deque methods : "+dqarr);
    	 
    	 System.out.println("\nActual dqarr : "+dqarr);
    	System.out.println("\nHere we can use peekFirst() method"
    			+ "\nto see first element :" +dqarr.peekFirst());
    	
    	System.out.println("\nHere we can use peekLast() method"
    			+ "\nto see last element :" +dqarr.peekLast());
    	
 
    	 
    	 
      }
}
