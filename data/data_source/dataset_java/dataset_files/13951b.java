public class GPTCloneBench  {

public int[] solution(String S, int[] P, int[] Q)  {
	
    int[] result = new int[P.length];
		
    for (int i = 0;
		 i < P.length;
		 i++)  {
		 
        int start = P[i];
			
        int end = Q[i];
			
        String subStr = S.substring(start, end + 1);
			
        if (subStr.contains("A"))  {
			
            result[i] = 1;
				
        
			} else if (subStr.contains("C"))  {
			
            result[i] = 2;
				
        
			} else if (subStr.contains("G"))  {
			
            result[i] = 3;
				
        
			} else  {
			
            result[i] = 4;
				
        
			}
    
		}
    return result;
		

	}


}