public class GPTCloneBench  {

	public int solution(int X, int[] A)  {
	
    int len = A.length;
		
    if (X > len)  {
		
        return -1;
			
    
		}
	int[] filled = new int[X + 1];
		
    int count = 0;
		
    for (int i = 0;
		 i < len;
		 ++i)  {
		
        if (A[i] <= 5)  {
			
            if (filled[A[i]] == 0)  {
				
                filled[A[i]] = 1;
					
                count++;
					
            
				}
            if (count == X)  {
				
                return i;
					
            
				}
        
			}
    
		}
    return -1;
		

	}


}