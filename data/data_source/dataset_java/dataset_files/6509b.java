public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    HashSet<Integer> leaves = new HashSet<>();
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (!leaves.contains(A[i])) leaves.add(A[i]);
			
        if (leaves.size() == X) return i;
			
    
		}
    return -1;
		

	}


}