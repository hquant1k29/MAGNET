public class GPTCloneBench  {

public int [] solution (String S, int [] P, int [] Q)  {
	
    int [] answer = new int [P.length];
		
    char [] chars = S.toCharArray ();
		
    int [] [] cumulativeAnswers = new int [4] [chars.length + 1];
		
    for (int iii = 0;
		
    iii < chars.length;
		 iii ++)  {
		
        if (iii > 0)  {
			
            for (int zzz = 0;
				
            zzz < 4;
				 zzz ++)  {
				
                cumulativeAnswers [zzz] [iii + 1] = cumulativeAnswers [zzz] [iii];
					
            
				}
        
			}
        switch (chars [iii])  {
			
            case 'A' :
                cumulativeAnswers [0] [iii + 1] ++;
				
                break;
				
            case 'C' :
                cumulativeAnswers [1] [iii + 1] ++;
				
                break;
				
            case 'G' :
                cumulativeAnswers [2] [iii + 1] ++;
				
                break;
				
        
			}
    
		}
    for (int iii = 0;
		
    iii < P.length;
		 iii ++)  {
		
        if((cumulativeAnswers [0] [Q [iii] + 1] - cumulativeAnswers [0] [P [iii]]) > 0)  {
			
                answer[iii] = 1;
				
            
			} else if((cumulativeAnswers [1] [Q [iii] + 1] - cumulativeAnswers [1] [P [iii]]) > 0)  {
			
                answer[iii] = 2;
				
            
			} else if((cumulativeAnswers [2] [Q [iii] + 1] - cumulativeAnswers [2] [P [iii]]) > 0)  {
			
                answer[iii] = 3;
				
            
			} else  {
			
                answer[iii] = 4;
				
        
			}
    
		}
    return answer;
		

	}


}