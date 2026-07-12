public class GPTCloneBench  {

 public int solution(int X, int[] A)  {
	
    int[] leaves = new int[X+1];
		
    int filledPositions = 0;
		
    for (int i = 0;
		 i<A.length;
		 i++)  {
		
        if (leaves[A[i]] == 0)  {
			
            leaves[A[i]] = 1;
				
            filledPositions++;
				
        
			}
        if (filledPositions == X)  {
			
            return i;
				
        
			}
    
		}
    return -1;
		

	}


}