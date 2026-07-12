public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    int [] emptyPosition = new int[X];
		
    for (int i = 0;
		 i < X;
		 i++)  {
		
        emptyPosition[i] = i+1;
			
    
		}
    for (int i = 0;
		 i < A.length;
		 i ++)  {
		
        if (emptyPosition[A[i]-1] != 0)  {
			
            emptyPosition[A[i]-1] = 0;
				
            X--;
				
            if (X == 0)  {
				
                return i;
					
            
				}
        
			}
    
		}
    return -1;
		

	}


}