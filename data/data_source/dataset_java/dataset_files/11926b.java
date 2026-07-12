public class GPTCloneBench  {

public int solution(int [] A)  {
	
    int[] distinctValues = Arrays.stream(A).distinct().toArray();
		
    return distinctValues.length == A.length ? PERMUTATION : NOT_PERMUTATION;
		

	}


}