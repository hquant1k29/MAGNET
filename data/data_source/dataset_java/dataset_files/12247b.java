public class GPTCloneBench  {

 
public int solution (final int X, final int [] A)  {
	
    int[] sumArray = new int[X];
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (A[i] <= X)  {
			
            sumArray[A[i] - 1] = 1;
				
        
			}
    
		}
    int currSum = 0;
		
    for (int i = 0;
		 i < X;
		 i++)  {
		
        currSum += sumArray[i];
			
        if (currSum == X)  {
			
            return i;
				
        
			}
    
		}
    return -1;
		

	}


}