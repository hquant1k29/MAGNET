public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int[] count = new int[X];
		
    int jumps = X;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (count[A[i] - 1] == 0)  {
			
            count[A[i] - 1]++;
				
            jumps--;
				
        
			}
        if (jumps == 0)
            return i;
			
    
		}
    return -1;
		

	}


}