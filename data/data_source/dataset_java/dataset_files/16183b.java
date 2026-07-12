public class GPTCloneBench  {

static int findMIN (int [] A, int c)  {
	
    return IntStream.range(c, A.length)
            .reduce((i, j) -> A[i] > A[j] ? j : i)
            .getAsInt();
		

	}


}