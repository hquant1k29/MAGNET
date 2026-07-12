public class GPTCloneBench  {

public static int solution (int X, int [] A)  {
	
    boolean[] seen = new boolean[X + 1];
		
    int left = X;
		
    for (int i = 0;
		 i < A.length;
		 i ++)  {
		
        if (!seen [A [i]])  {
			
            seen [A [i]] = true;
				
            left--;
				
            if (left == 0)  {
				
                return i;
					
            
				}
        
			}
    
		}
    return -1;
		

	}


}