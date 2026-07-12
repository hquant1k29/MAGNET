public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    Set<Integer> uniqueElements = new HashSet<Integer>();
		
    for(int i=0;
		 i<A.length;
		i++) {
		
        uniqueElements.add(A[i]);
			
        if (uniqueElements.size() == X)  {
			
            return i;
				
        
			}
    
		}
    return -1;
		

	}


}