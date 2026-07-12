public class GPTCloneBench  {

public static int solution (int X, int [] A)  {
	
    int i=0;
		
    Set<Integer> uniqueNumbers = new HashSet<>();
		
    while (i<A.length)  {
		
        uniqueNumbers.add(A[i]);
			
        if(uniqueNumbers.size() == X) return i;
			
        i++;
			
    
		}
    return -1;
		

	}


}