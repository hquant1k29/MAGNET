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
        int midVal = (int) chars[iii];
			
        if (midVal == 65)  {
			
            cumulativeAnswers [0] [iii + 1] ++;
				
        
			}
        else if(midVal == 67)  {
			
            cumulativeAnswers [1] [iii + 1] += cumulativeAnswers [0] [iii + 1];
				
        
			}
        else if(midVal == 71)  {
			
            cumulativeAnswers [2] [iii + 1] += cumulativeAnswers [1] [iii + 1];
				
        
			}
        else  {
			
            cumulativeAnswers [3] [iii + 1] += cumulativeAnswers [2] [iii + 1];
				
        
			}
    
		}
    for (int iii = 0;
		
    iii < P.length;
		 iii ++)  {
		
        for (int zzz = 0;
			
        zzz < 4;
			 zzz ++)  {
			
            if ((cumulativeAnswers [zzz] [Q [iii] + 1] - cumulativeAnswers [zzz] [P [iii]]) > 0)  {
				
                answer [iii] = zzz + 1;
					
                break;
					
            
				}
        
			}
    
		}
    return answer;
		

	}


}