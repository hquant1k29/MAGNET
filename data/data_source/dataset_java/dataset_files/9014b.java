public class GPTCloneBench  {

  public int solution (int X, int [] A)  {
	
        int len = A.length;
		
        if (X > len)  {
		
            return - 1;
			
        
		}
        HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
		
        int jumped = 0;
		
        for (int i = 0;
		 i < len;
		 i++)  {
		
            int x = A[i];
			
            if (x <= X)  {
			
                if (!map.containsKey(x))  {
				
                    map.put(x, i);
					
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