public class GPTCloneBench  {

 
public int solution (int X, int [] A)  {
	
    int len = A.length;
		
    if (X > len)  {
		
        return - 1;
			
    
		}
    // Create an array of booleans to store the indices
    boolean[] isFilled = new boolean[X];
		
    int jumped = 0;
		
    // Loop through the array
    for (int i = 0;
		 i < len;
		 i++)  {
		
        // Get the value of the current element
        int x = A[i];
			
        // If the value is in the required range
        if (x <= X)  {
			
            // If it was not found before, set the corresponding index of the array to true
            if (!isFilled[x - 1])  {
				
                isFilled[x - 1] = true;
					
                jumped += 1;
					
                // If all were found, return the i index
                if (jumped == X)  {
					
                    return i;
						
                
					}
            
				}
        
			}
    
		}
    return - 1;
		

	}


}