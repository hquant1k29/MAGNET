public class GPTCloneBench  {

public int solution(int X, int [] A) {
	
    int[] slots = new int [X];
		
    int jump = 0;
		
    for(int i =0;
		 i < A.length;
		 i++) {
		
        if(slots[A[i]-1] == 0) {
			
            slots[A[i]-1]++;
				
            jump++;
				
            if(jump == X) {
				
                return i;
					
            
				}
        
			}
    
		}
    return -1;
		

	}


}