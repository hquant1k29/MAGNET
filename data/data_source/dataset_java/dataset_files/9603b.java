public class GPTCloneBench  {

public int solution (final int X, final int [] A)  {
	
    boolean [] emptyPosition = new boolean [X];
		
    for (int i = 0;
		
    i < X;
		 i ++)  {
		
        emptyPosition[i] = true;
			
    
		}
    for (int i = 0;
		
    i < A.length;
		 i ++)  {
		
        emptyPosition[A[i]-1] = false;
			
        if (allFalse(emptyPosition))  {
			
            return i;
				
        
			}
    
		}
    return - 1;
		

	}


}