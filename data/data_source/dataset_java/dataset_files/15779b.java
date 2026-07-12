public class GPTCloneBench  {

public int solution(int X, int[] A) {
	
    int sum = 0;
		
    int sumV = X*(X+1)/2;
		
    Set<Integer> set = new HashSet<>();
		
    for(int i=0;
		 i<A.length;
		 i++) {
		
        if(A[i]<=X && set.add(A[i])) {
			
            sum += A[i];
				
            if(sum==sumV) return i;
				
        
			}
    
		}
    return -1;
		

	}


}