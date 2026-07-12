public class GPTCloneBench  {

public int solution (int X, int [] A) {
	
    Set <Integer> leaves = new HashSet<>();
		
    for(int i = 0;
		 i < A.length;
		 i++)  {
		
        if(leaves.add(A[i]) && A[i] == X && leaves.size() == X)  {
			
            return i;
				
        
			}
    
		}
    return - 1;
		

	}


}