public class GPTCloneBench  {

  public int solution (int X, int [] A)  {
	
SortedSet<Integer> sset = new TreeSet<Integer>();
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (A[i] <= X) sset.add(A[i]);
			
        if (sset.size() == X) return i;
			
    
		}
    return -1;
		

	}


}