public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int[] duplicateChecker = new int[X];
		
    int requiredSteps = 0;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (duplicateChecker[A[i] - 1] == 0)  {
			
            duplicateChecker[A[i] - 1] = 1;
				
            requiredSteps++;
				
            if (requiredSteps == X)  {
				
                return i;
					
            
				}
        
			}
    
		}
    return -1;
		

	}


}