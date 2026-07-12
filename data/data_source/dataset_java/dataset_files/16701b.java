public class GPTCloneBench  {

static int findMIN (int [] A, int c)  {
	
    return Arrays.stream(A, c, A.length)
            .mapToObj(i -> i)
            .min(Integer::compareTo)
            .orElse(A[c]);
		

	}


}