public class GPTCloneBench  {

 public int [] solution (String S, int [] P, int [] Q)  {
	
    final char [] chars = S.toCharArray ();
		
    final int [] ints = new int [S.length()];
		
    for (int i = 0;
		 i < S.length();
		 i++)  {
		
        ints[i] = characterMapping.get(chars[i]);
			
    
		}
    int [] outcomes = new int [Q.length];
		
    for (int j = 0;
		 j < P.length;
		 j++)  {
		
        if (P [j] == Q [j])  {
			
            outcomes [j] = ints[P [j]];
				
            break;
				
        
			} 
        int min = Arrays.stream(Arrays.copyOfRange(ints, P[j], Q[j] + 1)).min().getAsInt();
			
        outcomes[j] = min;
			
    
		}
    return outcomes;
		

	}


}