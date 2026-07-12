public class GPTCloneBench  {

  public int solution (int X, int [] A)  {
	
    int[] leaves = new int[X+1];
		
    int counter = 0;
		
    for (int i = 0;
		
        i < A.length;
		 i ++)  {
		
        if(A[i] <= X) {
			
            if(leaves[A[i]] == 0) {
				
                leaves[A[i]]++;
					
                counter++;
					
            
				}
            if(counter == X) return i;
				
        
			}
    
		}
    return -1;
		

	}


}