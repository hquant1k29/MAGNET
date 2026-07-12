public class GPTCloneBench  {

 public int solution(int H, int[] F)  {
	
    int[] elements = F;
		
    int total = 0;
		
    int requiredTotal = H * (H + 1) / 2;
		
    HashSet<Integer> numSet = new HashSet<>();
		
    
    for (int i = 0;
		 i < elements.length;
		 i++)  {
		
      if (elements[i] <= H && !numSet.contains(elements[i]))  {
			
        total += elements[i];
				
        if (total == requiredTotal)
          return i;
				
        
        numSet.add(elements[i]);
				
      
			}
    
		}
    return -1;
		

	}


}