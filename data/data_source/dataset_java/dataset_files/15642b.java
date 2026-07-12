public class GPTCloneBench  {

 public int solution (final int X, final int [] A)  {
	
    Set<Integer> track = IntStream.rangeClosed(1, X).boxed().collect(Collectors.toSet());
		
    return IntStream.range(0, A.length).filter(i -> track.remove(A[i]) && track.isEmpty()).findFirst().orElse(-1);
		

	}


}