public class GPTCloneBench  {

public int solution (final int X, final int [] A)  {
	
    int [] track = new int[X+1];
		
    int count = X;
		
    for(int i=0;
		 i<A.length;
		 i++) {
		
        if(track[A[i]] == 0) {
			
            track[A[i]] = 1;
				
            count--;
				
        
			}
        if(count == 0) return i;
			
    
		}
    return -1;
		

	}


}