public class GPTCloneBench  {

public int solution(int X, int [] B) {
	
    TreeSet <Integer> tset = new TreeSet<Integer>();
		
    for(int i = 0;
		 i < B.length;
		 i++) {
		
        if(B[i] <= X) tset.add(B[i]);
			
        if(tset.size() == X) return i;
			
    
		}
    return -1;
		

	}


}