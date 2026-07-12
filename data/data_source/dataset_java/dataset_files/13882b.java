public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int sumExpected = X * (X + 1) / 2;
		
    Set<Integer> set = new HashSet<>();
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (A[i] < 1 || A[i] > X || !set.add(A[i])) continue;
			
        sumExpected -= A[i];
			
        if (sumExpected == 0) return i;
			
    
		}
    return -1;
		

	}


}