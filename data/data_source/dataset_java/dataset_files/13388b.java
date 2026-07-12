public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    long sumX = X * (X + 1L) / 2;
		
    Set<Integer> set = new HashSet<>();
		
    long sumA = 0;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (set.add(A[i]))  {
			 
            sumA += A[i];
				
            if (sumA == sumX)
                return i;
				
        
			}
    
		}
    return -1;
		

	}


}