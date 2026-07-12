public class GPTCloneBench  {

 
public int solution (int X, int [] A)  {
	
    int len = A.length;
		
    if (X > len)  {
		 
        return -1;
			 
    
		} 
    int jumped = 0;
		 
    boolean [] isFilled = new boolean [X];
		 
    for (int i = 0;
		 i < len;
		 i++) {
		 
        int x = A[i];
			 
        if (x <= X && !isFilled[x-1])  {
			 
            isFilled[x-1] = true;
				 
            jumped++;
				 
            if (jumped == X)  {
				 
                return i;
					 
            
				} 
        
			} 
    
		} 
    return -1;
		

	}


}