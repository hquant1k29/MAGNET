public class GPTCloneBench  {

 public int [] solution (String S, int [] P, int [] Q)  {
	
    int[] ints = S.chars().map(c -> characterMapping.get((char)c)).toArray();
		
    int[] results = new int[P.length];
		
    for (int j = 0;
		 j < P.length;
		 j++)  {
		
        int min;
			
        if (P[j] == Q[j])  {
			
            min = ints[P[j]];
				
        
			} else  {
			
            min = IntStream.of(Arrays.copyOfRange(ints, P[j], Q[j] + 1)).min().getAsInt();
				
        
			}
        results[j] = min;
			
    
		}
    return results;
		

	}


}