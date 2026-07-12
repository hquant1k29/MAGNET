public class GPTCloneBench  {

public int[] solution(String S, int[] P, int[] Q)  {
	
    // initialize our impact factor array to be returned
    int[] impactFactor = new int[P.length];
		
    // iterate through all the queries
    for(int i = 0;
		 i<P.length;
		 i++) {
		
        String strand = S.substring(P[i], Q[i]+1);
			
        if(strand.contains("A")) {
			
            impactFactor[i] = 1;
				
        
			}else if(strand.contains("C")) {
			
            impactFactor[i] = 2;
				
        
			}else if(strand.contains("G")) {
			
            impactFactor[i] = 3;
				
        
			}else {
			
            impactFactor[i] = 4;
				
        
			}
    
		}
    // return our impact factor 
    return impactFactor;
		

	}


}