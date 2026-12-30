package Queue;

import java.util.PriorityQueue;
import java.util.Queue;

public class PriorityQueuePractice {
public static void main(String[] args) {
	
	Queue<Integer> pq = new PriorityQueue<>();
	
	                                                                //Data Structure
	//Default behaviour --> Integers --> min value --> high priority --> minHeap
	//In priority queue the minimum value element has higher priority
	// So any method applies on any element that element has minimum value
	
	System.out.println("\n-----Under MinHeap Data Structure Priority Queue-----\n");
	pq.offer(40);
	pq.offer(50);
	pq.offer(10);
	pq.offer(20);
	pq.offer(30);
	
	System.out.println("\nThe Original Priority Queue : "+pq);
	

	System.out.println("\nRemoved Element : "+pq.poll());
	System.out.println("\nRemoving element using poll() method "
			+ "\nthe minimum value element gonna remove: "+pq);
	
	
	System.out.println("\nHere we can see in the queue "
			+ "\nthe minimum value is 20, so "
			+ "\nthe peek() method shows the minimum value element : "+pq.peek());
	
	
	Queue<Integer> pq1 = new PriorityQueue<>((a,b)-> b-a);
	
	// After entering (a,b)-> b-a it become maxHeap
	// So maxHeap -->behaviour-->Integers--> Max Value --> High Priority
	
	pq1.offer(40);
	pq1.offer(50);
	pq1.offer(10);
	pq1.offer(20);
	pq1.offer(30);
	
	System.out.println("\n-----Under MaxHeap Data Structure Priority Queue-----\n");
	System.out.println("\nThe Original Priority Queue : "+pq1);
	

	System.out.println("\nRemoved Element : "+pq1.poll());
	System.out.println("\nRemoving element using poll() method "
			+ "\nthe minimum value element gonna remove: "+pq1);
	
	
	System.out.println("\nHere we can see in the queue "
			+ "\nthe minimum value is 20, so "
			+ "\nthe peek() method shows the minimum value element : "+pq1.peek());
	
	
	
	
	}
}
