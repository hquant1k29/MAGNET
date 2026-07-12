public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	
 LinkedHashSet<Integer> lhset = new LinkedHashSet<Integer>();
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (A[i] <= X) lhset.add(A[i]);
			
        if (lhset.size() == X) return i;
			
    
		}
    return -1;
		

	}


}