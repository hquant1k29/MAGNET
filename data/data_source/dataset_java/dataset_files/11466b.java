public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    Set<Integer> set = new HashSet<>();
		
    int sumX = IntStream.range(0, X + 1).sum();
		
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