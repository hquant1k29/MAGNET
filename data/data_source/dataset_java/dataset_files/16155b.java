public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int N = A.length;
		
    int[] isPresent = new int[X];
		
    int step = 0;
		
    for (int i = 0;
		 i < N;
		 i++)  {
		
        if (A[i] <= X && isPresent[A[i] - 1] == 0)  {
			
            step++;
				
            isPresent[A[i] - 1] = 1;
				
        
			}
        if (step == X)
            return i;
			
    
		}
    return -1;
		

	}


}