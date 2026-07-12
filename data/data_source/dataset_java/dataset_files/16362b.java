public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    Set<Integer> set = new HashSet<>();
		
    int sumX = (X * (X + 1)) / 2;
		
    int sumA = 0;
		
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