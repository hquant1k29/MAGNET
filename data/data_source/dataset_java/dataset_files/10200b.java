public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int i = 0;
		
    TreeSet<Integer> set = new TreeSet<>();
		
    while (i < A.length && set.size() != X)  {
		
        set.add(A[i++]);
			
    
		}
    return set.size() == X ? i-1 : -1;
		

	}


}