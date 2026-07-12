public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    if (X > A.length)
        return -1;
		
    int[] isFilled = new int[X];
		
    int jumped = 0;
		
    java.util.Arrays.fill(isFilled, 0);
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if ((A[i] <= X) && (isFilled[A[i]-1] == 0))  {
			
            isFilled[A[i]-1] = 1;
				
            jumped ++;
				
            if (jumped  == X)
                return i;
				
        
			}
    
		}
    return -1;
		

	}


}