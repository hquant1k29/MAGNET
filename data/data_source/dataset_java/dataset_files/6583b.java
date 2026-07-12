public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    Set<Integer> leaves = new HashSet<Integer>();
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        leaves.add(A[i]);
			
        if (A[i] == X && leaves.size() == X)  {
			
            return i;
				
        
			}
    
		}
    return -1;
		

	}


}