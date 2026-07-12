public class GPTCloneBench  {

public int solution (int X, int[] A)  {
	
    int len = A.length;
		
    boolean [] isThere = new boolean[X+1];
		
    int cmp = 0;
		
    for (int t = 0;
		 t<len;
		 t++)  {
		
        if(!isThere[A[t]]) {
			
            isThere[A[t]] = true;
				
            cmp++;
				
            if(cmp == X) return t;
				
        
			}
    
		}    
    return -1;
		  

	}


}