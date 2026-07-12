public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	
    boolean[] filled = new boolean[X+1];
		
    int total = 0;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (!filled[A[i]])  {
			
            filled[A[i]] = true;
				
            total += A[i];
				
        
			}
        if (total == (X * (X + 1) / 2)) {
			
            return i;
				
        
			}
    
		}
    return -1;
		

	}


}