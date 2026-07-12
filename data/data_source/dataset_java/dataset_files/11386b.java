public class GPTCloneBench  {

public static int solution (int X, int [] A)  {
	
    Set<Integer> uniqueNums = new HashSet<>();
		
    for (int index=0;
		 index<A.length;
		 index++) {
		
        if (uniqueNums.add(A[index]) && X == uniqueNums.size())  {
			
            return index;
				
        
			}
    
		}
    return -1;
		

	}


}