public class GPTCloneBench  {

  public int[] solution (String S, int[] P, int[] Q)  {
	
        int[] result = new int[P.length];
		        // convert S string to char
        char[] characters = S.toCharArray();
		        // map between character and integer
        int[] charMapping = new int[256];
		
        for (int i = 0;
		 i < 256;
		 i++)
             charMapping[i] = (int) characters[i];
		        for (int i = 0;
		 i < P.length;
		 i++)  {
		
            int minValue = 5;
			
            for (int j = P[i];
			 j < Q[i];
			 j++)  {
			
                int num = charMapping[S.charAt(j)];
				
                if (num < minValue)  {
				
                    minValue = num;
					
                
				}
            
			}
            result[i] = minValue;
			
        
		}
        return result;
	}


}