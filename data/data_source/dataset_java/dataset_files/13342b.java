public class GPTCloneBench  {

public int solution(int X, int[] A) {
	
    boolean[] isExist = new boolean[X+1];
		
    int totalSum = 0;
		
    int currentSum = 0;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (A[i] <= X && !isExist[A[i]])  {
			
            currentSum += A[i];
				
            isExist[A[i]] = true;
				
        
			}
        if (currentSum == totalSum) return i;
			
    
		}
    return -1;
		

	}


}