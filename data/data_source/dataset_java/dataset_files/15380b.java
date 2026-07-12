public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    Set<Integer> neededElements = new HashSet<>();
		
    for(int i = 1;
		 i <= X;
		 i++)  {
		
        neededElements.add(i);
			
    
		}
    for(int i = 0;
		 i< A.length;
		 i++)  {
		
        neededElements.remove(A[i]);
			
        if(neededElements.isEmpty()) {
			
            return i;
				
        
			}
    
		}
    return -1;
		

	}


}