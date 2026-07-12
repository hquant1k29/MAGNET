public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int N = A.length;
		
    int[] pos = new int[X];
		
    int missing = X;
		
    for (int i = 0;
		 i < N;
		 i++)  {
		
        if (pos[A[i] - 1] == 0)  {
			
            pos[A[i] - 1] = i + 1;
				
            missing--;
				
        
			}
        if (missing == 0)
            return i;
			
    
		}
    return -1;
		

	}


}