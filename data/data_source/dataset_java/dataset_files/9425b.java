public class GPTCloneBench  {

	public int[] solution(String S, int[] P, int[] Q)  {
	
    int[] answer = new int[P.length];
		
    int[] answers = new int[S.length() + 1];
		    for (int i = 0;
		 i < S.length();
		 i++)  {
		
        if (i > 0)  {
			
            for (int c = 0;
				 c < 4;
				 c++)  {
				
                answers[i + 1] = answers[i];
					
            
				}
        
			}
        switch (S.charAt(i))  {
			
            case 'A':
                answers[i + 1] = 1;
				
                break;
				
            case 'C':
                answers[i + 1] = 2;
				
                break;
				
            case 'G':
                answers[i + 1] = 3;
				
                break;
				
            case 'T':
                answers[i + 1] = 4;
				
                break;
				
        
			}
    
		}
    for (int i = 0;
		 i < P.length;
		 i++)  {
		
        int minValue = Integer.MAX_VALUE;
			
        for (int j = P[i];
			 j <= Q[i];
			 j++)  {
			
            minValue = Math.min(minValue, answers[j]);
				
        
			}
        answer[i] = minValue;
			
    
		}
    return answer;
		

	}


}