public class GPTCloneBench  {

    public int[] solution(String S, int[] P, int[] Q)  {
	
        int[] counts = new int[5];
		
        int[][] factors = new int[S.length()][5];
		
        int[] result = new int[P.length];
		        for (int i = 0;
		 i < S.length();
		 i++)  {
		
            counts[S.charAt(i) - 'A']++;
			
            System.arraycopy(counts, 0, factors[i], 0, 5);
			
        
		}        for (int i = 0;
		 i < P.length;
		 i++)  {
		
            int start = P[i];
			
            int end = Q[i];
			
            for (int j = 1;
			 j < 5;
			 j++)  {
			
                if (factors[end][j] > (start == 0 ? 0 : factors[start - 1][j]))  {
				
                    result[i] = j;
					
                    break;
					
                
				}
            
			}
        
		}        return result;
		

	}


}