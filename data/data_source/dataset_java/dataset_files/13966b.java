public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	
    Map<Integer, Integer> map = new HashMap<Integer, Integer>();
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (A[i] <= X)  {
			
            map.put(A[i], i);
				
            if (map.size() == X)  {
				
                return i;
					
            
				}
        
			}
    
		}
    return -1;
		

	} 


}