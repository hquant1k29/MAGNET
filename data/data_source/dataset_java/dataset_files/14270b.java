public class GPTCloneBench  {

 public int[] solution(String S, int[] P, int[] Q)  {
	
    int[] map = S.chars().map(c -> characterMapping.get((char) c)).toArray();
		
    return IntStream.range(0, P.length).map(i -> P[i] == Q[i] ? map[P[i]] : IntStream.range(P[i], Q[i]).map(j -> map[j]).min().orElse(Integer.MAX_VALUE)).toArray();
		

	}


}