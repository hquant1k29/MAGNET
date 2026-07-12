public class GPTCloneBench  {

 public static int solution (int x, int [] A) {
	
    boolean[] seen = new boolean[x];
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (A[i] <= x)  {
			
            seen[A[i] - 1] = true;
				
            int j = 0;
				
            while (j < seen.length)  {
				
                if (!seen[j])  {
					
                    break;
						
                
					}
                if (j == seen.length - 1)  {
					
                    return i;
						
                
					}
                j++;
					
            
				}
        
			}
    
		}
    return -1;
		

	}


}