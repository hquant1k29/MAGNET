public class GPTCloneBench  {

 public int solution(int[] A)  {
	
    Arrays.sort(A);
		
    for (int i = 0;
		 i < A.length;
		 i++)
        if (A[i] != i + 1)
            return NOT_PERMUTATION;
		
    return PERMUTATION;
		

	}


}