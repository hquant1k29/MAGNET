public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    boolean[] leaves = new boolean[X+1];
		
    int sum = X;
		    for(int i=0;
		i<A.length;
		i++) {
		
        if(!leaves[A[i]]) {
			
            leaves[A[i]]=true;
				
            sum--;
				
            if(sum==0) return i;
				
        
			}
    
		}
    return -1;
		

	}


}