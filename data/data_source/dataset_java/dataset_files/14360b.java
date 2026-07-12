public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	
    boolean[] emptyPosition = new boolean[X+1];
		
    int sum = 0;
		
    for (int i=0;
		 i<A.length;
		 i++)  {
		
        if (!emptyPosition[A[i]])  {
			
            sum += A[i];
				
            if (sum == (X * (X + 1)) / 2)  {
				
                return i;
					
            
				}
            emptyPosition[A[i]] = true;
				
        
			}
    
		}
    return -1;
		

	}


}