public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	
Collection<Integer> collection = new ArrayList<Integer>();
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (A[i] <= X) collection.add(A[i]);
			
        if (collection.size() == X) return i;
			
    
		}
    return -1;
		

	}


}