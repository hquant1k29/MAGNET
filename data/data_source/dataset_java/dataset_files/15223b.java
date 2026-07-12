public class GPTCloneBench  {

public int solution_v2(final int X, final int[] A)  {
	
    int[] emptyPosition = new int[X];
		
    int counter = 0;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (emptyPosition[A[i] - 1] == 0)  {
			
            emptyPosition[A[i] - 1] = 1;
				
            counter++;
				
            if (counter == X)  {
				
                return i;
					
            
				}
        
			}
    
		}
    return -1;
		

	}


}