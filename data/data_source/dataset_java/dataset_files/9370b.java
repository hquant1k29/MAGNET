public class GPTCloneBench  {

public int solution(int X,int[] A) {
	
   HashSet<Integer> leaves = new HashSet<>();
		
   for (int i = 0;
		i < A.length;
		i++) {
		
       if (leaves.add(A[i]) && leaves.size()==X) return i;
			
   
		}
    return -1;
		

	}


}