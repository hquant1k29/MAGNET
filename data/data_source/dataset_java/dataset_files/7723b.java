public class GPTCloneBench  {

   public int solution (int X, int [] A)  {
	
        int len = A.length;
		
        if (X > len)  {
		
            return - 1;
			
        
		}
        List<Integer> list = new ArrayList<Integer>();
		
        int jumped = 0;
		
        for (int i = 0;
		 i < len;
		 i ++)  {
		
            int x = A [i];
			
            if (x <= X)  {
			
                if (!list.contains(x))  {
				
                    list.add(x);
					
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