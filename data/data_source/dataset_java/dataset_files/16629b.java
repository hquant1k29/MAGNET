public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    Set<Integer> set = new HashSet<>();
		
    int sum1 = (X * (X + 1)) / 2;
		
    int sum2 = 0;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (!set.add(A[i])) continue;
			
        sum2 += A[i];
			
        if (sum1 == sum2 && set.size() == X+1) return i;
			
    
		}
    return -1;
		

	}


}