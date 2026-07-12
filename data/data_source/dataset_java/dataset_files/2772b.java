public class GPTCloneBench  {

public int[] solution(String S, int[] P, int[] Q)  {
	
    int[] answer = new int[P.length];
		
    char[] chars = S.toCharArray();
		
    int[][] cumulativeAnswers = new int[4][chars.length + 1];
		
    for (int iii = 0;
		 iii < chars.length;
		 iii++)  {
		
        if (iii > 0)  {
			
            for (int zzz = 0;
				 zzz < 4;
				 zzz++)  {
				
                cumulativeAnswers[zzz][iii + 1] = cumulativeAnswers[zzz][iii];
					
            
				}
        
			}
        int indexTo = 0;
			
        switch (chars[iii])  {
			
            case 'A':
                indexTo = 0;
				
                break;
				
            case 'C':
                indexTo = 1;
				
                break;
				
            case 'G':
                indexTo = 2;
				
                break;
				
            case 'T':
                indexTo = 3;
				
                break;
				
        
			}
        cumulativeAnswers[indexTo][iii + 1] += 1;
			
    
		}
    for (int iii = 0;
		 iii < P.length;
		 iii++)  {
		
        for (int zzz = 0;
			 zzz < 4;
			 zzz++)  {
			
            if ((cumulativeAnswers[zzz][Q[iii] + 1] - cumulativeAnswers[zzz][P[iii]]) > 0)  {
				
                answer[iii] = zzz + 1;
					
                break;
					
            
				}
        
			}
    
		}
    return answer;
		

	}


}