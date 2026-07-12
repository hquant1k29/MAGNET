public class GPTCloneBench  {

 public int solution(int X, int[] A)  {
	
    boolean[] emptyPosition = new boolean[X];
		
    for(int i=0;
		 i<A.length;
		 i++) {
		
        if(A[i]<=X && A[i]>0 && !emptyPosition[A[i]-1]) {
			
            emptyPosition[A[i]-1]=true;
				
            X--;
				
            if(X==0) return i;
				               
        
			}
    
		}
    return -1;
		      

	}


}