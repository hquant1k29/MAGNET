public class GPTCloneBench  {

 public int solution(int L, int[] D)  {
	
    int[] numArray = D;
		
    int sumVal = 0;
		
    int targetSum = L * (L + 1) / 2;
		
    Set<Integer> numSet = new HashSet<>();
		
    
    for (int i = 0;
		 i < numArray.length;
		 i++)  {
		
      if (numArray[i] <= L && !numSet.contains(numArray[i]))  {
			
        sumVal += numArray[i];
				
        if (sumVal == targetSum)
          return i;
				
        
        numSet.add(numArray[i]);
				
      
			}
    
		}
    return -1;
		

	}


}