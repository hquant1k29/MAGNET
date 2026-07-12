public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    Set<Integer> set = new HashSet<>();
		
    int sum1 = X * (X + 1) / 2;
		
    int sum2 = 0;
		
    return IntStream.range(0, A.length)
            .filter(i -> !set.contains(A[i]) && ((sum2 += A[i]) == sum1 || set.add(A[i]) == false))
            .findFirst().orElse(-1);
		

	}


}