public class GPTCloneBench  {

static int search(int[] A, int K)  {
	
    int index = A.length;
		
    do  {
		
        if (A[--index] == K) return index;
			
    
		} while (index > 0);
		
    return -1;
		

	}


}