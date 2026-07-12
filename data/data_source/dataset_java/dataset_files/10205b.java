public class GPTCloneBench  {

 public static int solution (int X, int [] A) {
	
    HashSet<Integer> counter = new HashSet<>();
		
    for (int i = 0;
		 i<A.length;
		 i++) {
		
        counter.add(A[i]);
			
        if(counter.size()==X) {
			
            return i;
				
        
			}
    
		}
    return -1;
		

	}


}