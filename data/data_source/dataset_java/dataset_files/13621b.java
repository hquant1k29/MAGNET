public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	
    PriorityQueue<Integer> pq = new PriorityQueue<Integer>();
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (A[i] <= X)  {
			
            pq.offer(A[i]);
				
            if (pq.size() == X)  {
				
                return i;
					
            
				}
        
			}
    
		}
    return -1;
		

	} 


}