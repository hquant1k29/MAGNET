public class GPTCloneBench  {

 public int solution(int R, int[] B)  {
	
    int[] array = B;
		
    int sum = 0;
		
    int targetSum = R * (R + 1) / 2;
		
    Set<Integer> numSet = new HashSet<>();
		
    
    for (int idx = 0;
		 idx < array.length;
		 idx++)  {
		
      if (array[idx] <= R && !numSet.contains(array[idx]))  {
			
        sum += array[idx];
				
        if (sum == targetSum)
          return idx;
				
        
        numSet.add(array[idx]);
				
      
			}
    
		}
    return -1;
		

	}


}