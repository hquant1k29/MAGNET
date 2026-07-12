public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    boolean[] complete = new boolean[A.length+1];
		
    int sumExpected = X * (X + 1) / 2;
		
    int sumActual = 0;
		
    for(int i = 0;
		 i < A.length;
		 i++)  {
		
        if(!complete[A[i]])  {
			
            sumActual += A[i];
				
            complete[A[i]] = true;
				
        
			}
        if(sumActual == sumExpected) return i;
			
    
		}
    return -1;
		

	}


}