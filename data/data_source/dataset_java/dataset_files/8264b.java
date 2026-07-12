public class GPTCloneBench  {

public int solution(int X,int[] A) {
	
    TreeSet<Integer> leaves = new TreeSet<>();
		
    for(int i =0;
		i < A.length;
		i++) {
		
        if(leaves.add(A[i]) && leaves.size()==X)  {
			
            return i;
				
        
			}
    
		}
    return -1;
		

	}


}