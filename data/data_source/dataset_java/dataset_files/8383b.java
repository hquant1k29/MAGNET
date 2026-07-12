public class GPTCloneBench  {

 
    public int solution (int X, int [] A)  {
	
        int len = A.length;
		
        if (X > len)  {
		
            return - 1;
			
        
		}
        boolean [] isFilled = new boolean [X];
		
        int hopped = 0;
		
        for (int i = 0;
		 i < len;
		 i ++)  {
		
            int x = A [i];
			
            if (x <= X)  {
			
                boolean currIndex = x - 1;
				
                if (!isFilled [currIndex])  {
				
                    isFilled [currIndex] = true;
					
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