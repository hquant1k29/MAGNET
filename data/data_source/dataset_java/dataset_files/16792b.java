public class GPTCloneBench  {

public int solution_v9(final int X, final int[] A)  {
	
    final boolean[] emptyPosition = new boolean[X];
		
    int count = 0;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (!emptyPosition[A[i] - 1])  {
			
            emptyPosition[A[i] - 1] = true;
				
            count++;
				
            if (count == X)  {
				
                return i;
					
            
				}
        
			}
    
		}
    return -1;
		

	}


}