public class GPTCloneBench  {

public static void main(String args[])  {
	
    int array [] =  {
		33, 55, 13, 46, 87, 42, 10, 34
		};
    PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());
		
    for (Integer i : array)  {
		
        pq.add(i);
			
    
		}
    for(int i = 0;
		 i < 5;
		 ++i)  {
		
        System.out.println("Largest 5: " + pq.poll());
			
    
		}
    System.out.println("Largest is: " + pq.peek());
		

	}


}