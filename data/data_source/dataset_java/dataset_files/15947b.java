public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    int j = 0, y = -1;
		
    int[] b = new int[X];
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (A[i] <= X && b[A[i]-1] == 0)  {
			
            b[A[i]-1]++;
				
            j++;
				
            if (j == X)  {
				
                y = i;
					
                break;
					
            
				}
        
			}
    
		}
    return y;
		

	}


}