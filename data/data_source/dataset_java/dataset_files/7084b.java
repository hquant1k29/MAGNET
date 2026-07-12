public class GPTCloneBench  {

 
public int [] solution(String S, int [] P, int[] Q)  {
	
    int[] answer = new int[P.length];
		
    char[] chars = S.toCharArray();
		
    int[][] cumulativeAnswers = new int[4][chars.length + 1];
		
    for (int i = 0;
		 i < chars.length;
		 i++)  {
		
        switch (chars[i])  {
			
            case 'A':
                cumulativeAnswers[0][i + 1] = cumulativeAnswers[0][i] + 1;
				
                break;
				
            case 'C':
                cumulativeAnswers[1][i + 1] = cumulativeAnswers[1][i] + 1;
				
                break;
				
            case 'G':
                cumulativeAnswers[2][i + 1] = cumulativeAnswers[2][i] + 1;
				
                break;
				
            case 'T':
                cumulativeAnswers[3][i + 1] = cumulativeAnswers[3][i] + 1;
				
                break;
				
        
			}
    
		}
    for (int i = 0;
		 i < P.length;
		 i++)  {
		
        for (int j = 0;
			 j < 4;
			 j++)  {
			
            if (cumulativeAnswers[j][Q[i]+1] - cumulativeAnswers[j][P[i]] > 0)  {
				
                answer[i] = j + 1;
					
                break;
					
            
				}
        
			}
    
		}
    return answer;
		

	}


}