public class GPTCloneBench  {

static int findMIN (int [] A, int c)  {
	
    int minIndex = c;
		
    int minValue = A[c];
		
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