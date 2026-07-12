public class GPTCloneBench  {

static int findMIN (int [] A, int c)  {
	
    int min = c;
		
    for (int i = c+1;
		 i < A.length;
		 i++)  {
		
        min = A[i] < A[min] ? i : min;
			
    
		}
    return min;
		

	}


}