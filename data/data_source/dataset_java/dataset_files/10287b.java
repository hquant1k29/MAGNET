public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int[] steps = new int[X + 1];
		
    int sum = 0;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (steps[A[i]] == 0)  {
			
            sum += A[i];
				
            steps[A[i]]++;
				
            if (sum == (X * (X + 1)) / 2)  {
				
                return i;
					
            
				}
        
			}
    
		}
    return -1;
		

	}


}