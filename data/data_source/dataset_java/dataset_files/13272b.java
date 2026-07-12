public class GPTCloneBench  {

 public static int solution (int x, int [] A)  {
	
    int[] count = new int[x];
		
    int numFilled = 0;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (A[i] <= x)  {
			
            count[A[i] - 1]++;
				
            if (count[A[i] - 1] == 1)  {
				
                numFilled++;
					
            
				}
        
			}
        if (i >= x - 1 && numFilled == x)  {
			
            return i;
				
        
			}
    
		}
    return -1;
		

	}


}