public class GPTCloneBench  {

public int solution (int X, int[] A)  {
	
    Set<Integer> hSet = new HashSet<>();
		
    int i = 0;
		
    while(i < A.length) {
		
        if (A[i] <= X)  {
			
            hSet.add(A[i]);
				
        
			}
        if(hSet.size() == X) {
			
            return i;
				
        
			}
        i++;
			
    
		}
    return -1;
		

	}


}