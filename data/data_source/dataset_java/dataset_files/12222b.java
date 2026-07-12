public class GPTCloneBench  {

 public int solution(int [] A)  {
	
    Map<Integer, Integer> map = new LinkedHashMap<>();
		
    for(int i = 0;
		 i < A.length;
		 i++) {
		
       if(map.containsKey(A[i])) {
			
           return NOT_PERMUTATION;
				
       
			}
       map.put(A[i], 1);
			
    
		}
    return map.size() == A.length ? PERMUTATION : NOT_PERMUTATION;
		

	}


}