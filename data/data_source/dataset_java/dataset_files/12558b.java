public class GPTCloneBench  {

static int findMIN (int [] A, int c)  {
	
    int minIndex = c;
		
    for (int i = c + 1;
		 i < A.length;
		 i++)  {
		
        if (A[i] < A[minIndex]) minIndex = i;
			
    
		}
    return minIndex;
		

	}


}