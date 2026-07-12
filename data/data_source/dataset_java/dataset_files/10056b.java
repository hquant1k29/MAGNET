public class GPTCloneBench  {

   
 public int solution (int X, int [] A)  {
	
    if (X > A.length)
        return - 1;
		
    int [] isFilled = new int [X];
		
    int jumped = 0;
		
    for (int i = 0;
		 i < A.length;
		 i ++)  {
		
        if (A [i] <= X)  {
			
            if (isFilled [A[i] - 1] == 0)  {
				
                isFilled [A[i] - 1]++;
					
                jumped++;
					
                if (jumped == X)
                    return i;
					
            
				}
        
			}
    
		}
    return - 1;
		

	}


}