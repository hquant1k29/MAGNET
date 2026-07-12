public class GPTCloneBench  {

 public int[] solution(String S, int[] P, int[] Q)  {
	
        int[] result = new int[P.length];
		        // convert S string to int[]
        int[] integers = new int[S.length()];
		
        for (int i = 0;
		 i < S.length();
		 i++)
             integers[i] = charMapping.get(S.charAt(i));
		        for (int i = 0;
		 i < P.length;
		 i++)  {
		
            int minIntValue = 5;
			
            for (int j = P[i];
			 j <= Q[i];
			 j++)  {
			
                int intValue = integers[j];
				
                if (intValue < minIntValue)  {
				
                    minIntValue = intValue;
					
                
				}
            
			}
            result[i] = minIntValue;
			
        
		}
        return result;
	}


}