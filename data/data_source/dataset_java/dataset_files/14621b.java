public class GPTCloneBench  {

public static int solution (int X, int [] A)  {
	
    Set<Integer> distinct = new HashSet<>();
		
    for(int i=0;
		 i<A.length;
		 i++) {
		
        distinct.add(A[i]);
			
        if(distinct.size() == X)
            return i;
			
    
		}
    return -1;
		

	}


}