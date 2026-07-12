public class GPTCloneBench  {

 
public int solution (int X, int [] A)  {
	
    int len = A.length;
		
    if (X > len)  {
		
        return - 1;
			
    
		}
    // Create an array which stores which values were found
    boolean[] isFilled = new boolean[X];
		
    int jumped = 0;
		
    // Traverse the array 
    for (int i = 0;
		 i < len;
		 i ++)  {
		
        int x = A [i];
			
        // Check if the value is in the required range
        if (x <= X)  {
			
            // If it was not found yet, mark it
            if (!isFilled [x - 1])  {
				
                isFilled [x - 1] = true;
					
                jumped += 1;
					
                // Once all were found, return the i index
                if (jumped == X)  {
					
                    return i;
						
                
					}
            
				}
        
			}
    
		}
    return - 1;
		

	}


}