public class GPTCloneBench  {

 public int solution (final int X, int [] A)  {
	
    int counter = X;
		
    int C [] = new int[X+1];
		
    for(int i=0;
		 i<A.length;
		 i++) {
		
        if(C[A[i]]==0) {
			
            C[A[i]]= 1;
				
            counter --;
				
            if(counter ==0) return i;
				
        
			}  
    
		}
    return -1;
		   

	}


}