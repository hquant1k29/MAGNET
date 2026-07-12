public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    boolean seen[] = new boolean[X + 1];
		
    int count = 0;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (!seen[A[i]])  {
			
            seen[A[i]] = true;
				
            count++;
				
            if (count >= X) return i;
				
        
			}
    
		}
    return -1;
		

	}


}