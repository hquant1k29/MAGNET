public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int requiredSum = X * (X + 1) / 2;
		
    Boolean[] checkArray = new Boolean[X + 1];
		
    int sum = 0;
		    for(int i = 0;
		 i < A.length;
		 i++)  {
		
        if(checkArray[A[i]] == null)  {
			
            sum += A[i];
				
            checkArray[A[i]] = true;
				
        
			}
        if(sum == requiredSum) return i;
			
    
		}
    return -1;
		

	}


}