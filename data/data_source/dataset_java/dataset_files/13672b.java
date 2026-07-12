public class GPTCloneBench  {

public int[] solution(String S, int[] P, int[] Q)  {
	
    int[] result = new int[P.length];
		
    for(int i = 0;
		 i < P.length;
		 i++) {
		
        int start = P[i];
			
        int end = Q[i];
			
        String subString = S.substring(start, end+1);
			
        if(subString.contains("A"))  {
			
            result[i] = 1;
				
        
			} else if(subString.contains("C"))  {
			
            result[i] = 2;
				
        
			} else if(subString.contains("G"))  {
			
            result[i] = 3;
				
        
			} else  {
			
            result[i] = 4;
				
        
			}
    
		}
    return result;
		

	}


}