public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int N = A.length;
		
    if (X > N)  {
		
        return -1;
			
    
		}
    int[] check = new int[X];
		
    int cover = 0;
		
    for (int i = 0;
		 i < N;
		 i++)  {
		
        if (check[A[i] - 1] == 0)  {
			
            check[A[i] - 1] = 1;
				
            cover++;
				
            if (cover == X)  {
				
                return i;
					
            
				}
        
			}
    
		}
    return -1;
		

	}


}