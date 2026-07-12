public class GPTCloneBench  {

 public int solution(int M, int[] A)  {
	
    int goal = M;
		
    int targetSum = goal*(goal+1)/2;
		
    int sum = 0;
		
    Set<Integer> set = new HashSet<>();
		
    
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
      if (A[i] <= goal && !set.contains(A[i]))  {
			
        sum += A[i];
				
        if (sum == targetSum)
          return i;
				
        
        set.add(A[i]);
				
      
			}
    
		}
    return -1;
		

	}


}