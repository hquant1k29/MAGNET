public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    int [] B = new int[X+1];
		
    int count = 0;
		
    for(int i = 0;
		 i < A.length;
		 i++) {
		
        int v = A[i];
			
        if(B[v] == 0 && v <= X) {
			
            B[v] = 1;
				
            count ++;
				
        
			}
        if(count == X) {
			
            return i;
				
        
			}
    
		}
    return -1;
		

	}


}