public class GPTCloneBench  {

public int solution(final int X, final int[] A)  {
	
    Set<Integer> validPositions = new HashSet<Integer>();
		
    for(int i = 1;
		 i <= X;
		 i++)  {
		
        validPositions.add(i);
			
    
		}
    for(int i = 0;
		 i < A.length;
		 i++)  {
		
        validPositions.remove(A[i]);
			
        if(validPositions.isEmpty())  {
			
            return i;
				
        
			}
    
		}
    return -1;
		

	}


}