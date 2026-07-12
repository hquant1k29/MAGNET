public class GPTCloneBench  {

 
    public int solution (int X, int [] A)  {
	
        int len = A.length;
		
        if (X > len)  {
		
            return - 1;
			
        
		}
        int [] isFilled = new int [X];
		
        int hopped = 0;
		
        Arrays.fill (isFilled, 0);
		
        for (int i = 0;
		 i < len;
		 i ++)  {
		
            int x = A [i];
			
            if (x <= X)  {
			
                int currIndex = x - 1;
				
                if (isFilled [currIndex] == 0)  {
				
                    isFilled [currIndex] = 1;
					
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