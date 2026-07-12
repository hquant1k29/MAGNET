public class GPTCloneBench  {

public int solution(int X, int [] C) {
	
    LinkedHashSet<Integer> lset = new LinkedHashSet<Integer>();
		
    for(int i = 0;
		 i < C.length;
		 i++) {
		
        if(C[i] <= X) lset.add(C[i]);
			
        if(lset.size() == X) return i;
			
    
		}
    return -1;
		

	}


}