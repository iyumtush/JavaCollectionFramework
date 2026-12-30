package Queue;

import java.util.LinkedList;
import java.util.Queue;

public class LinkedListQueue 
{
     public static void main(String[] args) 
        {
    	 
    	 Queue<Integer> qlist = new LinkedList<>();
    	 
    	 qlist.offer(10); //Here the offer() method add the element in the  qlist
    	 qlist.offer(20);
    	 qlist.offer(30);
    	 qlist.offer(40);
    	 qlist.offer(50);
    	
    	 
    	 System.out.println("The offer() method add "
    	 		   + "\nthe element in the Queue : " +qlist);
    	 
    	 qlist.poll();
    	 
    	 System.out.println("\nThe poll() method remove "
    	 		+ "\nthe first element from the Queue : " +qlist);
    	 
    	 System.out.println("\nThe peek() method shows "
    	 		+ "\nthe first element in the Queue : "+qlist.peek());
    	 
    	 
        }
}
