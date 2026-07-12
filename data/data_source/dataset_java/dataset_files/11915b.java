public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int sumExpected = (X*(X+1))/2;
		
    int[] reached = new int[X+1];
		
    int index = 0;
		
    int sumReached = 0;
		
    while (index < A.length && sumReached<sumExpected) {
		
        if (A[index] <= X && reached[A[index]] == 0) {
			
            sumReached += A[index];
				
            reached[A[index]] = 1;
				
        
			}
        index++;
			
    
		}
    return sumReached == sumExpected ? index-1 : -1;
		

	}


}