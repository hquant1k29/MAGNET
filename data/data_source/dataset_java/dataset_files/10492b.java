public class GPTCloneBench  {

 public int solution(int X, int [] A)  {
	
    Set<Integer> hset = new HashSet<>();
		
    for (int i = 0;
		 i < A.length && A[i] <= X;
		 i++)  {
		
        hset.add(A[i]);
			
        if (hset.size() == X) return i;
			
    
		}
    return -1;
		

	}


}