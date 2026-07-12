public class GPTCloneBench  {

 
public int [] solution (String S, int [] P, int [] Q)  {
	
    int [] answer = new int [P.length];
		
    for (int iii = 0;
		 iii < P.length;
		 iii ++)  {
		
        int start = P[iii];
			
        int end = Q[iii];
			
        String subString = S.substring(start, end + 1);
			
        char[] characters = subString.toCharArray();
			
        char minChar = 'T';
			
        for (int zzz = 0;
			 zzz < characters.length;
			 zzz++)  {
			
            if (characters[zzz] < minChar)  {
				
                minChar = characters[zzz];
					
            
				}
        
			}
        if (minChar == 'A')  {
			
            answer[iii] = 1;
				
        
			} else if (minChar == 'C')  {
			
            answer[iii] = 2;
				
        
			} else if (minChar == 'G')  {
			
            answer[iii] = 3;
				
        
			} else  {
			
            answer[iii] = 4;
				
        
			}
    
		}
    return answer;
		

	}


}