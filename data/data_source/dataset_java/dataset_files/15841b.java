public class GPTCloneBench  {

static int findMIN (int [] A, int c)  {
	
    return Arrays.stream(A, c, A.length)
            .boxed()
            .min(Comparator.naturalOrder())
            .orElse(A[c]);
		

	}


}