public class GPTCloneBench  {

 public static int solution (int x, int [] A)  {
	
    int[] count = new int[x];
		
    for(int i = 0;
		 i < A.length;
		 i++)  {
		
        if(A[i] <= x)
            count[A[i] - 1]++;
			
        if(i >= x - 1)  {
			
            int j = 0;
				
            while (j < x)  {
				
                if(count[j] == 0)
                    break;
					
                if(j == x - 1)
                    return i;
					
                j++;
					
            
				}
        
			}
    
		}
    return -1;
		

	}


}