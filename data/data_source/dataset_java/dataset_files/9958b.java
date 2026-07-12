public class GPTCloneBench  {

  public int[] solution(String S, int[] P, int[] Q)  {
	
        int[] result = new int[P.length];
		        for (int i = 0;
		 i < P.length;
		 i++)  {
		
            int min = 5;
			
            for (int j = P[i];
			 j < Q[i];
			 j++)  {
			
                int num = S.charAt(j);
				
                if (num < min)  {
				
                    min = num;
					
                
				}
            
			}
            result[i] = min;
			
        
		}
        return result;
		

	}


}