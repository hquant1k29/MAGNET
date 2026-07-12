public class GPTCloneBench  {

 public int [] solution(String S, int [] P, int [] Q)  {
	
    char [] chars= S.toCharArray();
		
    int [] map = new int[chars.length];
		
    IntStream.range(0, chars.length).forEach(i -> map[i] = characterMapping.get(chars[i]));
		
    
    int [] result = new int [P.length];
		
    IntStream.range(0, P.length).forEach(i ->  {
		
        int min= P[i] == Q[i] ? map[P[i]] : Arrays.stream(map, P[i], Q[i] + 1).min().getAsInt();
			
        result[i] = min;
			
    
		});
		
    return result;
		

	}


}