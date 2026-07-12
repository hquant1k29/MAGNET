public class GPTCloneBench  {

	public int[] solution(String S, int[] P, int[] Q)  {
	
		int[] answer = new int[P.length];
		
    int[] answers = new int[S.length()];
		    for(int i = 0;
		 i < S.length();
		 i++)  {
		
        int letter = 0;
			
        switch (S.charAt(i))  {
			
            case 'A':
                letter = 1;
				
                break;
				
            case 'C':
                letter = 2;
				
                break;
				
            case 'G':
                letter = 3;
				
                break;
				
            case 'T':
                letter = 4;
				
                break;
				
        
			}
        answers[i] = letter;
			
    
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