public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int sumA = Arrays.stream(A).sum();
		
    int total = IntStream.rangeClosed(1,X).sum();
		
    return sumA - total;
		

	}


}