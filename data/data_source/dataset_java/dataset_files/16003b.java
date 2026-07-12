public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
     HashSet<Integer> leaves = new HashSet<>();
		
     int i = 0;
		
     while (i < A.length && ! (leaves.add(A[i]) && leaves.size()==X))  {
		
        i++;
			
     
		}
     return i < A.length ? i : -1;
		

	}


}