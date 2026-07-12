public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    Set<Integer> leaves = new HashSet<>(X);
		
    int i = 0;
		
    while (i < A.length)  {
		
        leaves.add(A[i]);
			
        if (leaves.size() == X) return i;
			
        i++;
			
    
		}
    return -1;
		

	}


}