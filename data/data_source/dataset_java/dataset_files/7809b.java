public class GPTCloneBench  {

	 public int[] solution(String S, int[] P, int[] Q)  {
	
    int[] answer = new int[P.length];
		
    int[] ans = new int[S.length() + 1];
		    for (int i = 0;
		 i < S.length();
		 i++)  {
		
        if (i > 0)  {
			
            for (int n = 0;
				 n < 4;
				 n++)  {
				
                ans[i + 1] = ans[i];
					
            
				}
        
			}
        switch (S.charAt(i))  {
			
            case 'A':
                ans[i + 1] = 1;
				
                break;
				
            case 'C':
                ans[i + 1] = 2;
				
                break;
				
            case 'G':
                ans[i + 1] = 3;
				
                break;
				
            case 'T':
                ans[i + 1] = 4;
				
                break;
				
        
			}
    
		}    for (int i = 0;
		 i < P.length;
		 i++)  {
		
        int minValue = Integer.MAX_VALUE;
			
        for (int j = P[i];
			 j <= Q[i];
			 j++)  {
			
            minValue = Math.min(minValue, ans[j]);
				
        
			}
        answer[i] = minValue;
			
    
		}
    return answer;
		

	}


}