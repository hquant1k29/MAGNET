public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int diff = 0;
		
    Set<Integer> set = new HashSet<>();
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        set.add(A[i]);
			
        diff = i - set.size();
			
        if (diff == 0) return i;
			
    
		}
    return -1;
		

	}


}