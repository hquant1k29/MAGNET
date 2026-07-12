public class GPTCloneBench  {

static int findMIN (int [] A, int c)  {
	
    return IntStream.range(c, A.length).boxed()
            .min(Comparator.comparing(i -> A[i]))
            .orElse(c);
		

	}


}