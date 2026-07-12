public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    Set<Integer> leaves = new HashSet<>();
		
    int i = 0;
		
    while(i < A.length && leaves.size() < X)  {
		
        leaves.add(A[i++]);
			
    
		}
    return (leaves.size() == X) ? i - 1 : -1;
		

	}


}