public class GPTCloneBench  {

 public int[] solution(String S, int[] P, int[] Q)  {
	
    int[] ints = S.chars().map(c -> characterMapping.get((char) c)).toArray();
		
    return IntStream.range(0, P.length).map(i -> Arrays.stream(ints, P[i], P[i] == Q[i] ? P[i] + 1 : Q[i] + 1).min().getAsInt()).toArray();
		

	}


}