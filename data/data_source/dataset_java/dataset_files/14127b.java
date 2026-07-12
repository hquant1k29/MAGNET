public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int time = -1;
		
    int[] leafs = new int[X];
		
    int filled = 0;
		
    for(int x=0;
		 x<A.length;
		 x++) {
		
        if(A[x]<=X && leafs[A[x]-1]==0) {
			
            leafs[A[x]-1]=1;
				
            filled++;
				
        
			}
        if(filled==X) {
			
            time=x;
				
            break;
				
        
			}
    
		}
    return time;
		

	}


}