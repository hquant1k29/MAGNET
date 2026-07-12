public class GPTCloneBench  {

 
    public int solution (int X, int [] A)  {
	
        int len = A.length;
		
        if (X > len)  {
		
            return - 1;
			
        
		}
        boolean [] isFilled = new boolean [X+1];
		
        int jumped = 0;
		
        for (int i = 0;
		 i < len;
		 i ++)  {
		
            int x = A [i];
			
            if (x <= X)  {
			
                boolean currIndex = x - 1;
				
                if (!isFilled [currIndex])  {
				
                    isFilled [currIndex] = true;
					
                    jumped += 1;
					
                    if (jumped == X)  {
					
                        return i;
						
                    
					}
                
				}
            
			}
        
		}
        return - 1;
		

	}


}