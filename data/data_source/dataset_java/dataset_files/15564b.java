public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    long s = X * (X + 1L) >> 1;
		
    long t = 0;
		
    boolean[] found = new boolean[X + 1];
		
    int count = 0;
		
    for (int i = 0;
		 i < A.length;
		 ++i)  {
		
        if (!found[A[i]])  {
			
            ++count;
				
            t += A[i];
				
            found[A[i]] = true;
				
        
			}
        if (t == s && count == X)
            return i;
			
    
		}
    return -1;
		

	}


}