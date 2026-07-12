public class GPTCloneBench  {

  public int[] solution (String S, int[] P, int[] Q)  {
	
        int[] output = new int[P.length];
		        int min;
		        char[] chrs = S.toCharArray();
		
        for (int i = 0;
		 i < P.length;
		 i++)  {
		
            min = 5;
			
            for(int j = P[i];
			 j <= Q[i];
			 j++)  {
			
                int chr = charMapping.get(chrs[j]);
				
                if(chr < min) min = chr;
				
            
			}
            output[i] = min;
			
        
		}
        return output;
		

	}


}