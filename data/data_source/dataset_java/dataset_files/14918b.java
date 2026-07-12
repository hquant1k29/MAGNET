public class GPTCloneBench  {

  public int solution (final int X, final int [] A)  {
	
    Integer[] buckets = new Integer[X + 1];
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (buckets[A[i]] == null)  {
			
            buckets[A[i]] = A[i];
				
            int j;
				
            for (j = 1;
				 j < buckets.length;
				 j++)  {
				
                if (buckets[j] == null)  {
					
                    break;
						
                
					}
            
				}
            if (j > X)  {
				
                return i;
					
            
				}
        
			}
    
		}
    return -1;
		

	}


}