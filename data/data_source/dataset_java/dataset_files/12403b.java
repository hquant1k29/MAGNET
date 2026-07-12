public class GPTCloneBench  {

static int search(int[] A, int K)  {
	
    for (int index = A.length - 1;
		 index >= 0;
		 index--)  {
		
        if (K == A[index]) return index;
			
    
		}
    return -1;
		

	}


}