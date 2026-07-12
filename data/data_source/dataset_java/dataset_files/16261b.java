public class GPTCloneBench  {

 public int solution(int X, int [] A)  {
	
    Set<Integer> uniqueSet = new HashSet<>();
		
    int i = 0;
		
    while (i < A.length)  {
		
        if (A[i] <= X) uniqueSet.add(A[i]);
			
        if (uniqueSet.size() == X) return i;
			
        i++;
			
    
		}
    return -1;
		

	}


}