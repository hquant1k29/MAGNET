public class GPTCloneBench  {

   
 public int solution (int X, int [] A)  {
	
    int len = A.length;
		
    if (len < X) return - 1;
		
    int [] isFilled = new int [X];
		
    int jumped = 0;
		
    for (int j = 0;
		 j < len;
		 j ++)  {
		
        int x = A [j];
			
        if (x <= X && isFilled [x - 1] == 0)  {
			
            isFilled [x - 1] = 1;
				
            jumped++;
				
            if (jumped == X) return j;
				
        
			}
    
		}
    return - 1;
		

	}


}