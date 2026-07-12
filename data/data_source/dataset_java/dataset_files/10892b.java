public class GPTCloneBench  {

 public int solution(int X, int[] A)  {
	
    int result = -1;
		
    Set<Integer> leaves = new LinkedHashSet<>();
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if(!leaves.contains(A[i]))  {
			
            leaves.add(A[i]);
				
            if (X <= leaves.size())  {
				
                result = i;
					
                break;
					
            
				}
        
			}
    
		}
    return result;
		

	}


}