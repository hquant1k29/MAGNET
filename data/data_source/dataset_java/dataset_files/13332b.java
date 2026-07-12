public class GPTCloneBench  {

public int solution(int X,int[] A) {
	
    HashSet<Integer> leaves = new HashSet<>();
		
    int size = A.length;
		
    for(int i=0;
		 i<size;
		 i++) {
		
        if(leaves.add(A[i]) && leaves.size()==X) return i;
			
    
		}
    return -1;
		

	}


}