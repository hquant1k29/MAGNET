public class GPTCloneBench  {

public static int solution(int X, Integer[] A)  {
	
    int[] count = new int[X];
		
    return IntStream.range(0, A.length)
        .peek(i -> count[Math.max(0, Math.min(X, A[i]) - 1)]++)
        .filter(i -> IntStream.range(0, X).allMatch(x -> count[x] > 0))
        .findFirst()
        .orElse(-1);
		

	}


}