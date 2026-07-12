public class GPTCloneBench  {

public static int solution(int X, int [] A)  {
	
    Set<Integer> distinctNumbers = new HashSet<Integer>();
		
    for(int i=0;
		 i<A.length;
		 i++)  {
		
        distinctNumbers.add(A[i]);
			
        if(distinctNumbers.size() == X)
            return i;
			
    
		}
    return -1;
		

	}


}