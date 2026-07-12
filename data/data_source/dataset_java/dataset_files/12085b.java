public class GPTCloneBench  {

 public static int solution (int x, int [] A) {
	
    int count = 0;
		
    for(int i=0;
		 i<A.length;
		 i++) {
		
        if(A[i] <= x) {
			
            count++;
				
            if(count == x) {
				
                return i;
					
            
				}
        
			}
    
		}
    return -1;
		

	}


}