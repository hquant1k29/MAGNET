public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	
    Set<Integer> set = new HashSet<>();
		
    int i = 0;
		
    while(i < A.length)  {
		
        if (A[i] <= X) {
			
            set.add (A[i]);
				
        
			}
        if (set.size() == X) {
			
            return i;
				
        
			}
        i++;
			
    
		}
    return -1;
		

	}


}