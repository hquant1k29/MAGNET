public class GPTCloneBench  {

 public int [] solution(String S, int [] P, int [] Q)  {
	
    int[] outcomes = new int[P.length];
		
    for (int i = 0;
		 i < P.length;
		 i++)  {
		
        if (P [i] == Q [i])  {
			
            outcomes [i] = characterMapping.get(S.charAt(P [i]));
				
        
			} 
        else  {
			
            outcomes [i] = S.substring(P[i], Q[i] + 1).chars().mapToObj(c -> characterMapping.get((char)c)).min(Integer::compare).get();
				
        
			}
    
		}
    return outcomes;
		

	}


}