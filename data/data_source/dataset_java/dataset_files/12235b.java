public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int sum = IntStream.rangeClosed(0,X).sum();
		
    return IntStream.of(A).distinct().sum() == sum ? A.length : -1;
		

	}


}