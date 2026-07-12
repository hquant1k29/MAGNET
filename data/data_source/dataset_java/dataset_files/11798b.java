public class GPTCloneBench  {

 
public int[] solution(String S, int[] P, int[] Q)  {
	
    int[] result = new int[P.length];
		
    for (int i=0;
		 i<P.length;
		 i++)  {
		
        String part = S.substring(P[i], Q[i]+1);
			
        if (part.contains("A"))  {
			
            result[i] = 1;
				
        
			} else if (part.contains("C"))  {
			
            result[i] = 2;
				
        
			} else if (part.contains("G"))  {
			
            result[i] = 3;
				
        
			} else  {
			
            result[i]=4;
				
        
			}
    
		}
    return result;
		

	}


}