public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	 
	ArrayList <Integer> alist = new ArrayList < Integer > ();
		
	 for (int i = 0;
		 i < A.length;
		 i++)  {
		
	   if (A[i] <= X)  {
			
		alist.add(A[i]);
				
	    
			}
	    if (alist.size() == X)  {
			
		return i;
				
	    
			}
	 
		}
	 return -1;
		

	}


}