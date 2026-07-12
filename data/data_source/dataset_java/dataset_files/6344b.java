public class GPTCloneBench  {

 
public int solution (int X, int [] A)  {
	
    int len = A.length;
		
    if (X > len)  {
		
        return - 1;
			
    
		}
    Set<Integer> filled = new HashSet<Integer>();
		
    int jumped = 0;
		
    for (int i = 0;
		
    i < len;
		 i ++)  {
		
        int x = A [i];
			
        if (x <= X)  {
			
            if (!filled.contains(x))  {
				
                filled.add(x);
					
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