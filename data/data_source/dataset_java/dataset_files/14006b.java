public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int total = A.length;
		
    if (X > total)
        return - 1;
		
    
    int[] required = new int[X];
		
    int jumps = 0;
		
    for (int i = 0;
		 i < total;
		 i++)  {
		
        if (A[i] <= X && required[A[i]-1] == 0)  {
			
            required[A[i]-1] = 1;
				
            jumps++;
				
            if (jumps == X)
                return i;
				
        
			}
    
		}
    return -1;
		

	}


}