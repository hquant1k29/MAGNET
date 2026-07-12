public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    Set<Integer> distinct = new HashSet<Integer>();
		
    for (int i = 0;
		 i < A.length ;
		 i++)  {
		
        if (A[i] <= X) distinct.add(A[i]);
			
        if (distinct.size() == X) return i;
			
    
		}
    return -1;
		

	}


}