public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int[] pos = new int[X + 1];
		
    int res = -1;
		
    int total = 0;
		    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (A[i] <= X)  {
			
            if (pos[A[i]] == 0)  {
				
                total++;
					
            
				}
            pos[A[i]] = 1;
				
            if (total == X)  {
				
                res = i;
					
                break;
					
            
				}
        
			}
    
		}    return res;
		

	}


}