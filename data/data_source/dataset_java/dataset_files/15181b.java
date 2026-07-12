public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int N = A.length;
		
    int[] pool = new int[X];
		
    int total = 0;
		
    for (int i = 0;
		 i < N;
		 i++)  {
		
        if (A[i] <= X && pool[A[i] - 1] == 0)  {
			
            pool[A[i]-1] = 1;
				
            total++;
				
            if (total == X)
                return i;
				
        
			}
    
		}
    return -1;
		

	}


}