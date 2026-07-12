public class GPTCloneBench  {

	public int[] solution(String S, int[] P, int[] Q)  {
	
		int[] answer = new int[P.length];
		
    int[] answers = new int[S.length()];
		    for(int i = 0;
		 i < S.length();
		 i++)  {
		
        char c = S.charAt(i);
			
        switch (c)  {
			
            case 'A':
                answers[i] = 1;
				
                break;
				
            case 'C':
                answers[i] = 2;
				
                break;
				
            case 'G':
                answers[i] = 3;
				
                break;
				
            case 'T':
                answers[i] = 4;
				
                break;
				
        
			}
    
		}    for(int i = 0;
		 i < P.length;
		 i++)  {
		
        int minValue = answers[P[i]];
			
        for(int j = P[i]+1;
			 j <= Q[i];
			 j++)
            minValue = Math.min(minValue, answers[j]);
			
        answer[i] = minValue;
			
    
		}    return answer;
		

	}


}