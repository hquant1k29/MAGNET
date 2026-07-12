public class GPTCloneBench  {

public int solution(int X, int[] A) {
	
    int path = X;
		
    boolean[] bridge = new boolean[X+1];
		
    for(int i=0;
		i<A.length;
		i++) {
		
        if(!bridge[A[i]]) {
			
            bridge[A[i]] = true;
				
            path--;
				
        
			}
        if(path==0) return i;
			
    
		}
    return -1;
		

	}


}