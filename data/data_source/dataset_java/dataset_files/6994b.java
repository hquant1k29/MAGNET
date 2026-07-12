public class GPTCloneBench  {

static int findMIN (int [] A, int c)  {
	
    int minValue = Integer.MAX_VALUE;
		
    int minIndex = c;
		
    for (int i = c;
		 i < A.length;
		 i++)  {
		
        if (A[i] < minValue)  {
			
            minValue = A[i];
				
            minIndex = i;
				
        
			}
    
		}
    return minIndex;
		

	}


}