public class GPTCloneBench  {

public int solution(int X, int [] A)  {
	
    HashSet<Integer> leaves = new HashSet<>();
		
    for (int i=0;
		 i<A.length;
		 i++)  {
		
        leaves.add(A[i]);
			
        if (leaves.size() == X && leaves.contains(X)) 
            return i;
			
        if (leaves.size() > X) 
            break;
			
    
		}
    return -1;
		

	}


}