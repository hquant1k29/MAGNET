public class GPTCloneBench  {

 
public int solution (int X, int [] A)  {
	
    int len = A.length;
		
    if (X > len)  {
		
        return - 1;
			
    
		}
    // Create a list which marks which values have been found
    List<Boolean> isFilled = new ArrayList<Boolean>();
		
    for (int i = 0;
		 i < X;
		 i++)
     {
		
        isFilled.add(false);
			
    
		}
    int jumped = 0;
		
    for (int i = 0;
		 i < len;
		 i++)  {
		
        int x = A[i];
			
        if (x <= X)  {
			
            // Set the value of the index to true if it was not found before
            if (!isFilled.get(x - 1))  {
				
                isFilled.set(x - 1, true);
					
                jumped += 1;
					
            
				}
            // Return the i index once all values were found
            if (jumped == X)  {
				
                return i;
					
            
				}
        
			}
    
		}
    return - 1;
		

	}


}