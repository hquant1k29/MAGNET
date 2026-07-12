public class GPTCloneBench  {

 public int solution(final int X, final int [] A)  {
	
    boolean[] emptyPosition = new boolean[X];
		
    for (int i = 0;
		 i < X;
		 i++)  {
		
        emptyPosition[i] = false;
			
    
		}
    int index = 0;
		
    while (index < A.length - 1)  {
		
        emptyPosition[A[index] - 1] = true;
			
        if (checkIfAllPresent(emptyPosition))  {
			
            return index;
				
        
			}
        index++;
			
    
		}
    return -1;
		

	}


}