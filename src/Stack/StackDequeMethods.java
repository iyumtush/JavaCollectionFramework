package Stack;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackDequeMethods {
 public static void main(String[] args) 
 {
	 Deque <Integer> dqstack = new ArrayDeque<>();
	 
	 dqstack.push(10);
	 dqstack.push(20);
	 dqstack.push(30);
	 dqstack.push(40);
	
	System.out.println("The Element in the "
			+ "\nArrayDeque stack are push using push() method");
	
	System.out.println("\nActual Stack : "+dqstack);
	 
	
	dqstack.pop();
	System.out.println("We can remove the element using pop() method : ");
	System.out.println("\nAfter poping element: "+dqstack);

	
	System.out.println("\nSimilairly here also we can "
			+ "\nuse the peek() method and its both type:"+dqstack.peek());
	 
 }
}
