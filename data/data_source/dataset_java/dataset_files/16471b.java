public class GPTCloneBench  {

public int solution(int X, int[] A) {
	
    boolean leaf[] = new boolean[X+1];
		
    int count = X;
		
    for(int i=0;
		 i<A.length;
		 i++) {
		
        if(!leaf[A[i]]) {
			
            leaf[A[i]] = true;
				
            count--;
				
        
			}
        if(count == 0)
            return i;
			
    
		}
    return -1;
		

	}


}