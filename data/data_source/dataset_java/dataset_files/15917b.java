public class GPTCloneBench  {

  public int solution (int X, int [] A)  {
	
    int[] leaves = new int[X + 1];
		
    int totalLeaves = 0;
		
    int res = -1;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (leaves[A[i]] == 0)  {
			
            leaves[A[i]] = 1;
				
            totalLeaves++;
				
            if (totalLeaves == X)  {
				
                res = i;
					
                break;
					
            
				}
        
			}
    
		}
    return res;
		

	}


}