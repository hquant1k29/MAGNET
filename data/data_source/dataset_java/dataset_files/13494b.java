public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    int steps = X;
		
    boolean [] B = new boolean[X+1];
		
    for(int i=0;
		 i< A.length;
		 i++) {
		
        if(!B[A[i]]) {
			
            B[A[i]]=true;
				
            steps--;
				
        
			}
        if(steps==0) return i;
			
    
		}
    return -1;
		

	}


}