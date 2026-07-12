public class GPTCloneBench  {

static int search(int[] A, int K)  {
	
    int index = 0;
		
    while (index < A.length)  {
		
        if (K == A[index]) return index;
			
        else index++;
			
    
		}
    return -1;
		

	}


}