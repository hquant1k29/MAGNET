public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    int res = -1;
		
    var filled = new int[X];
		
    int jump = 0;
		
    java.util.Arrays.fill(filled, 0);
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (A[i] <= X && filled[A[i]-1] == 0)  {
			
            filled[A[i]-1] = 1;
				
            jump ++;
				
            if (jump == X)  {
				
                res = i;
					
                break;
					
            
				}
        
			}
    
		}
    return res;
		

	}


}