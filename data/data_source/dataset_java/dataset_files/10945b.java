public class GPTCloneBench  {

static int search(int[] A, int K)  {
	
    for (int index = 0;
		 index < A.length;
		 index++)  {
		
        if (K == A[index]) return index;
			
    
		}
    return -1;
		

	}


}