public class GPTCloneBench  {

 public int [] solution (String S, int [] P, int [] Q)  {
	
    int N = S.length ();
		
    int M = P.length;
		
    int [] result = new int [M];
		
    Integer [][] lastOccurrencesMap = new Integer [3] [N];
		
    Set <Character> characterSet = new HashSet<Character>();
		
    characterSet.add('A');
		
    characterSet.add('C');
		
    characterSet.add('G');
		
    for (int i = 0;
		 i < N;
		 i++)  {
		
        char c = S.charAt(i);
			
        if (characterSet.contains(c))  {
			
            lastOccurrencesMap[c - 'A'][i] = i;
				
        
			}
    
		}
    for (int i = 0;
		 i < M;
		 i++)  {
		
        int startIndex = P[i];
			
        int endIndex = Q[i];
			
        int minimum = 4;
			
        for (int n = 0;
			 n < 3;
			 n++)  {
			
            if (lastOccurrencesMap[n][endIndex] != null && lastOccurrencesMap[n][endIndex] >= startIndex)  {
				
                minimum = n + 1;
					
                break;
					
            
				}
        
			}
        result[i] = minimum;
			
    
		}
    return result;
		

	}


}