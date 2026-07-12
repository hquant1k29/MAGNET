public class GPTCloneBench  {

public int solution (int X, int[] A)  {
	
    Set<Integer> distinctValues = new HashSet<Integer>();
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        distinctValues.add(A[i]);
			
        if (distinctValues.size() == X)  {
			
            return i;
				
        
			}
    
		}
    return -1;
		

	}


}