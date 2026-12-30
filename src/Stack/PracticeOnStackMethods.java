package Stack;

import java.util.Stack;

public class PracticeOnStackMethods {
public static void main(String[] args) 
{
	Stack<Integer> stack = new Stack<>();
	
	stack.add(10);
	stack.add(20);
	stack.add(30);
	stack.add(40);
	stack.add(50);
	
	System.out.println(stack);
	
	System.out.println("\nThe peek() method show the top element on stack"+stack.peek());
	
	stack.push(60);
	System.out.println("\nWe can add element on stack using push() method"+stack);
	
	System.out.println("\nBefore pop(): "+stack);
	stack.pop();
	System.out.println("\n We can pick/remove the last insert element using pop() method in stack");
	System.out.println("\n After pop(): "+stack);
	
	System.out.println("\nStack Element pos : "+stack);
	System.out.println("After using search() method we can search element"
			+ "\nand it will return "
			+ "\nthe index of element from topmost element eg.40"
			+ "\nIndex is : "+stack.search(40));
	
	System.out.println("\n if there is no such mnetioned "
			+ "\nelement then it will return -1");
	
	
	System.out.println("\nThe empty() method gives boolean"
			+ "\nresult for stack empty or not : "+stack.empty());

}
}
