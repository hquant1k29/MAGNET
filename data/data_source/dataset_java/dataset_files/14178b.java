public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	 
	Stack<Integer> stack = new Stack<Integer>();
		
	 for(int i = 0;
		 i < A.length;
		 i++)  {
		
	    if(A[i] <= X)  {
			
		stack.push(A[i]);
				
	    
			}
	    if(stack.size() == X)  {
			
		return i;
				
	    
			}
	 
		}
	 return -1;
		

	}


}