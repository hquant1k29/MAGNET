public class GPTCloneBench  {

 public static int solution (int X, int [] A)  {
	
    int[] markers = new int[X];
		
    int xTotal = 0;
		
    int ans = -1;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (markers[A[i]-1] == 0)  {
			
            markers[A[i]-1] = A[i];
				
            xTotal++;
				
            if (xTotal == X)  {
				
                ans = i;
					
                break;
					
            
				}
        
			}
    
		}
    return ans;
		

	}


}