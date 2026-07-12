public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    int len = A.length;
		
    if (X > len)  {
		
        return - 1;
			
    
		}
    int jumped = 0;
		
    String isFilled [] = new String [X];
		
    for(int i=0;
		 i<X;
		 i++) isFilled[i] = "false";
		    for (int i = 0;
		
    i < len;
		 i ++)  {
		
        int x = A [i];
			
        if (x <= X)  {
			
            if (isFilled [x - 1]=="false")  {
				
                isFilled [x - 1] = "true";
					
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