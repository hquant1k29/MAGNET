public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    Set<Integer> set = new HashSet<>();
		
    int s1 = X*(X+1)/2, s2 = 0;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (set.add(A[i])) s2 += A[i];
			    
        if (s1 == s2) return i;
			
    
		}
    return -1;
		

	}


}