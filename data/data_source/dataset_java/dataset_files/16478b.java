public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    Set<Integer> set = new HashSet<>();
		
    int sum = X * (X + 1) / 2;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (A[i] <= X && set.add(A[i]))  {
			
            sum -= A[i];
				
            if (sum == 0) return i;
				
        
			}
    
		}
    return -1;
		

	}


}