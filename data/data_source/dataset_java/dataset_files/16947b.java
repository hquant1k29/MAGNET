public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int N = A.length;
		
    int[] duplicate = new int[X];
		
    int needed = 0;
		
    for (int i = 0;
		 i < N;
		 i++)  {
		
        if (A[i] <= X && duplicate[A[i] - 1] == 0)  {
			
            duplicate[A[i] - 1] = 1;
				
            needed++;
				
            if (needed == X)
                return i;
				
        
			}
    
		}
    return -1;
		

	}


}