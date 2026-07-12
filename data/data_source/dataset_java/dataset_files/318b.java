public class GPTCloneBench  {

 public static int solution (int X, int [] A)  {
	
    int [] counter = new int [X + 1];
		
    int ans = - 1;
		
    int x = 0;
		
    for (int i = 0;
		
    i < A.length;
		 i ++)  {
		
        if (counter [A [i]] == 0)  {
			
            counter [A [i]] = A [i];
				
            for (int j = 1;
				 j < counter.length;
				 j++)  {
				
                if (counter[j] > 0)  {
					
                    x++;
						
                    if (x == X)  {
						
                        return i;
							
                    
						}
                
					}
            
				}
        
			}
    
		}
    return ans;
		

	}


}