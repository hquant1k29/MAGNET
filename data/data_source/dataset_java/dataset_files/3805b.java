public class GPTCloneBench  {

public int solution(final int X, final int[] B)  {
	
    Set<Integer> emptyPositions = new HashSet<Integer>();
		
    for (int j = 1;
		 j <= X;
		 j++)  {
		
        emptyPositions.add(j);
			
    
		}
    for (int j = 0;
		 j < B.length;
		 j++)  {
		
        emptyPositions.remove(B[j]);
			
        if (emptyPositions.size() == 0)  {
			
            return j;
				
        
			}
    
		}
    return -1;
		

	}


}