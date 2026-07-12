public class GPTCloneBench  {

public int solution (int X, int [] A) {
	
    Set <Integer> leaves = new HashSet<>();
		
    for(int i = 0;
		 i < A.length;
		 i++)  {
		
        leaves.add(A[i]);
			
        if (leaves.size()== X && A[i] == X)  {
			
            return i;
				
        
			}
    
		}
    return - 1;
		

	}


}