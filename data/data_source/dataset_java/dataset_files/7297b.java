public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Integer n = Integer.parseInt (args [0]);
		
    PriorityQueue<Integer> pq = new PriorityQueue<Integer>();
		
    while (System.in.available () > 0)  {
		
        pq.offer(System.in.readInt());
			
    
		}
    while(pq.size() > n)  {
		
        pq.poll();
			
    
		}
    System.out.println(pq.peek().toString());
		

	}


}