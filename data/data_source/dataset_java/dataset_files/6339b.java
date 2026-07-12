public class GPTCloneBench  {

 public int solution(int Q, int[] P)  {
	
    int[] arrP = P;
		
    int total = 0;
		
    int requiredTotal = Q * (Q + 1) / 2;
		
    LinkedHashSet<Integer> linkedHashSet = new LinkedHashSet<>();
		
    
    for (int i = 0;
		 i < arrP.length;
		 i++)  {
		
      if (arrP[i] <= Q && !linkedHashSet.contains(arrP[i]))  {
			
        total += arrP[i];
				
        if (total == requiredTotal)
          return i;
				
      
        linkedHashSet.add(arrP[i]);
				
      
			}
    
		}
    return -1;
		

	}


}