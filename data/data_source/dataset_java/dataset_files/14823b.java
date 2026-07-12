public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int total = X * (X + 1) / 2;
		
    boolean[] seen = new boolean[X + 1];
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (!seen[A[i]])  {
			
            total -= A[i];
				
            seen[A[i]] = true;
				
            if (total == 0) return i;
				
        
			}
    
		}
    return -1;
		

	}


}