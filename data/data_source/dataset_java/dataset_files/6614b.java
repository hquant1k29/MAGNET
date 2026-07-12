public class GPTCloneBench  {

 public int solution(int Z, int[] C)  {
	
    int[] arrC = C;
		
    int total = 0;
		
    int requiredTotal = Z * (Z + 1) / 2;
		
    Set<Integer> numSet = new HashSet<>();
		
    
    for (int i = 0;
		 i < arrC.length;
		 i++)  {
		
      if (arrC[i] <= Z && !numSet.contains(arrC[i]))  {
			
        total += arrC[i];
				
        if (total == requiredTotal)
          return i;
				
        
        numSet.add(arrC[i]);
				
      
			}
    
		}
    return -1;
		

	}


}