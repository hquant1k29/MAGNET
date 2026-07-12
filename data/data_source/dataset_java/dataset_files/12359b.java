public class GPTCloneBench  {

  public int solution(int X, int[] A)  {
	
    int sum = 0;
		
    int targetSum = IntStream.range(1, X + 1).sum();
		
    Set<Integer> unique = new HashSet<>();
		
    for(int i = 0;
		 i < A.length;
		 i++)  {
		
        unique.add(A[i]);
			
        sum += A[i];
			
        if (sum == targetSum && unique.size() == X) return i;
			
    
		}
    return -1;
		

	}


}