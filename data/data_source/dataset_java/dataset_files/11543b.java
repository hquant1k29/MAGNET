public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	
    int N = A.length;
		
    int [] B = new int[X+1];
		
    int sum = 0;
		
    for(int i=1;
		 i<=X;
		 i++) {
		
        B[i] = -1;
			
    
		}
    for(int i=0;
		 i<N;
		 i++) {
		
        if(B[A[i]] == -1) {
			
            B[A[i]] = i;
				
            sum++;
				
        
			}
        if(sum==X) {
			
            return i;
				
        
			}
    
		}
    return -1;
		

	}


}