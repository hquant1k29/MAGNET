public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    int res = -1;
		
    int [] filled = new int [X + 1];
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (A[i] <= X && filled[A[i]] == 0)  {
			
            filled[A[i]] = 1;
				
            X--;
				
            if (X == 0)  {
				
                res = i;
					
                break;
					
            
				}
        
			}
    
		}
    return res;
		

	}


}