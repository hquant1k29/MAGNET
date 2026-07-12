public class GPTCloneBench  {

public int solution(int X, int[] A) {
	
    HashSet<Integer> sequence = new HashSet<Integer>();
		
    for(int i=0;
		 i < A.length;
		 i++) {
		
        sequence.add(A[i]);
			
        if(sequence.size() == X)
            return i;
			
    
		}
    return -1;
		

	}


}