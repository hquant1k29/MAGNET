public class GPTCloneBench  {

 public static int solution (int X, int [] A)  {
	
    int ans = -1;
		
    int high = X;
		
    while (high > 0)  {
		
        boolean check = false;
			
        for (int i = 0;
			 i < A.length;
			 i++)  {
			
            if (A[i] == high)  {
				
                check = true;
					
                ans = i;
					
            
				}
        
			}
        if (check == false)  {
			
            return -1;
				
        
			}
        high--;
			
    
		}
    return ans;
		

	}


}