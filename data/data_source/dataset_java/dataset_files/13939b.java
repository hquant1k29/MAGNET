public class GPTCloneBench  {

   
 public int solution (int X, int [] A)  {
	
    int len = A.length, jumped = 0;
		
    int[] isFilled = new int[X+1];
		
    for (int i = 0;
		 i < len;
		 i++)  {
		
        if (isFilled[A[i]] == 0 && A[i] <= X)  {
			
            isFilled[A[i]]++;
				
            jumped++;
				
            if (jumped == X)
                return i;
				
        
			}
    
		}
    return -1;
		

	}


}