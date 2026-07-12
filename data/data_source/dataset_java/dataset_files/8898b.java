public class GPTCloneBench  {

 public static int solution (int X, int [] A)  {
	
    int ans = -1;
		
    int x = 0;
		
    int[] count = new int[X + 1];
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (count[A[i]] < 1)  {
			
            x++;
				
            count[A[i]]++;
				
            if (x == X) {
				
                return i;
					
            
				}
        
			}
    
		}
    return ans;
		

	}


}