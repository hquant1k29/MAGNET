public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    int jumps = 0, time = -1;
		
    int[] filled = new int[X];
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        int a = A[i];
			
        if (a <= X && filled[a - 1] == 0)  {
			
            filled[a - 1] = 1;
				
            jumps++;
				
            if (jumps == X)  {
				
                time = i;
					
                break;
					
            
				}
        
			}
    
		}
    return time;
		

	}


}