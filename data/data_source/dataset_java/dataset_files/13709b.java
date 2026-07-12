public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    Boolean[] counter = new Boolean[X + 1];
		
    int unseen = X;
		
    Arrays.fill(counter, Boolean.FALSE);
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (!counter[A[i]])  {
			
            counter[A[i]] = true;
				
            unseen--;
				
            if (unseen == 0) 
                return i;
				
        
			}
    
		}
    return -1;
		

	}


}