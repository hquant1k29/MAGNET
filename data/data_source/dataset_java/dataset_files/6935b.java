public class GPTCloneBench  {

public static int solution(int X, int [] A)  {
	
    int slots_filled = 0;
		
    int[] slots = new int[X+1];
		
    for(int i = 0;
		 i < A.length;
		 i++) {
		
        if(slots[A[i]] == 0) {
			
            slots_filled++;
				
            slots[A[i]] = i+1;
				
            if(slots_filled == X) {
				
                return i;
					
            
				}
        
			}
    
		}
    return -1;
		

	}


}