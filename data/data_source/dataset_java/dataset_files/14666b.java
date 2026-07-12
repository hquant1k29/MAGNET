public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        X -= (new HashSet<Integer>().add(A[i])) ? A[i] : 0;
			
        if (X == 0) return i;
			
    
		}
    return -1;
		

	}


}