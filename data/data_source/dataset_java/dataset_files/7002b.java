public class GPTCloneBench  {

 
    public int solution (int X, int [] A)  {
	
        int len = A.length;
		
        if (X > len)  {
		
            return - 1;
			
        
		}
        boolean [] isFilled = new boolean [X];
		
        int hopped = 0;
		
        Arrays.fill (isFilled, false);
		
        for (int i = 0;
		 
        i < len;
		 i ++)  {
		
            int x = A [i];
			
            if (x <= X)  {
			
                if (!isFilled [x - 1])  {
				
                    isFilled [x - 1] = true;
					
                    hopped += 1;
					
                    if (hopped == X)  {
					
                        return i;
						
                    
					}
                
				}
            
			}
        
		}
        return - 1;
		

	}


}