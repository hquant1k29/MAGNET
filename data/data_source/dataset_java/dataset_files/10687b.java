public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int[] counter = new int[X + 1];
		
    int sum = (1 + X) * X / 2;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (counter[A[i]] == 0)  {
			
            counter[A[i]] = A[i];
				
            sum -= A[i];
				
            if (sum == 0)  {
				
                return i;
					
            
				}
        
			}
    
		}
    return -1;
		

	}


}