public class GPTCloneBench  {

public int solution (int [] A)  {
	
    ArrayList<Integer> list = new ArrayList<>();
		
    for (int i : A) {
		
        if(i > A.length || list.contains(i)) {
			
            return NOT_PERMUTATION;
				
        
			}
        list.add(i);
			
    
		}
    return list.size() == A.length ? PERMUTATION : NOT_PERMUTATION;
		

	}


}