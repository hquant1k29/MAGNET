public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	
	Deque<Integer> deque = new ArrayDeque<Integer>();
		
	 for (int i = 0;
		 i < A.length;
		 i++)  {
		
	    if (A[i] <= X)  {
			
		deque.add(A[i]);
				
	    
			}
	    if (deque.size() == X)  {
			
		return i;
				
	    
			}
	 
		}
	 return -1;
		

	}


}