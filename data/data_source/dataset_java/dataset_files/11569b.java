public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int sumX = X * (X + 1) / 2;
		
    Set<Integer> set = new HashSet<>();
		
    int sumA = 0;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (set.size() == X) return i;
			
        if (!set.contains(A[i]))  {
			
            sumA += A[i];
				
            set.add(A[i]);
				
        
			}
        if (sumX == sumA) return i;
			
    
		}
    return -1;
		

	}


}