public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int[] pos = new int[X + 1];
		
    int jumps = 0;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (pos[A[i]] == 0)  {
			
            pos[A[i]]++;
				
            jumps++;
				
            if (jumps == X)
                return i;
				
        
			}
    
		}
    return -1;
		

	}


}