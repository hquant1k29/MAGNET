public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int sum = 0;
		
    boolean[] path = new boolean[A.length];
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (!path[A[i] - 1])  {
			
            path[A[i] - 1] = true;
				
            sum += A[i];
				
            if (sum == X * (X + 1) / 2)
                return i;
				
        
			}
    
		}
    return -1;
		

	}


}