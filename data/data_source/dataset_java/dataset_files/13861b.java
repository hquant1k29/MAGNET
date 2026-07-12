public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    Set <Integer> leaves = new LinkedHashSet<>();
		
    int i = 0;
		
    while(i < A.length)  {
		
        leaves.add(A[i]);
			
        if (leaves.size() == X && A[i] == X) return i;
			
        i++;
			
    
		}
    return -1;
		

	}


}