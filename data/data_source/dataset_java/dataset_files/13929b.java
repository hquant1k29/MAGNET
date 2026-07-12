public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int sum = X * (X + 1) / 2;
		
    Set<Integer> set = new HashSet<>();
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (A[i] > X || !set.add(A[i])) continue;
			
        sum -= A[i];
			
        if (sum == 0) return i;
			
    
		}
    return -1;
		

	}


}