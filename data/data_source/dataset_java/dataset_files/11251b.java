public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int sum = X*(X+1)/2;
		
    int[] leaves = new int[X+1];
		
    for(int i=0;
		 i< A.length;
		 i++) {
		
        if(leaves[A[i]] == 0) {
			
            leaves[A[i]] = 1;
				
            sum-=A[i];
				
        
			}
        if(sum == 0) return i;
			
    
		}
    return -1;
		

	}


}