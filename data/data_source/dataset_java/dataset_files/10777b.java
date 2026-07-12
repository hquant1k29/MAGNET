public class GPTCloneBench  {

 public int solution(int X, int [] A)  {
	
    int [] B = new int[X];
		
    Arrays.fill(B, 0);
		
    int sum =0;
		
    int r = 0;
		
    for(int i=0;
		 i<A.length;
		 i++) {
		
        if(A[i]<=X && B[A[i]-1]==0) {
			
            B[A[i]-1]=A[i];
				
            sum+=A[i];
				
            r=i;
				
            if(sum==((X*(X+1))/2))return r;
				
        
			}
    
		}
    return -1;
		

	}


}