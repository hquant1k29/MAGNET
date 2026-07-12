public class GPTCloneBench  {

 public int [] solution (String S, int [] P, int [] Q)  {
	
    char[] chars = S.toCharArray();
		
    int [] ints = IntStream.range(0, S.length()).map(i -> characterMapping.get(chars[i])).toArray();
		    int [] outcomes = Arrays.stream(P).map(p -> ints[p]).toArray();
		
    IntStream.range(0, P.length).filter(i -> P[i] != Q[i]).forEach(i -> outcomes[i] = IntStream.range(P[i], Q[i] + 1).map(j -> ints[j]).min().orElse(outcomes[i]));
		        
    return outcomes;
		

	}


}