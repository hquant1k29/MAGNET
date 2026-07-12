public class GPTCloneBench  {

 public int [] solution (String S, int [] P, int [] Q)  {
	
    int N = S.length ();
		
    int M = P.length;
		
    int [] result = new int [M];
		
    lastOccurencesIndexes = new ArrayList [3];
		
    Set <Character> charactersSet = new HashSet<Character>();
		
    charactersSet.add('A');
		
    charactersSet.add('C');
		
    charactersSet.add('G');
		
    for (int i = 0;
		 i < 3;
		 i++)  {
		
        lastOccurencesIndexes[i] = new ArrayList<Integer>();
			
    
		}
    for (int i = 0;
		 i < N;
		 i++) {
		
        char c = S.charAt(i);
			
        if (charactersSet.contains(c))  {
			
            lastOccurencesIndexes[c - 'A'].add(i);
				
        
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
			
            List<Integer> nestedList = lastOccurencesIndexes[n];
				
            for (int lastOccurenceIndex : nestedList)  {
				
                if (lastOccurenceIndex >= startIndex && lastOccurenceIndex <= endIndex)  {
					
                    minimum = n + 1;
						
                    break;
						
                
					}
            
				}
        
			}
        result[i] = minimum;
			
    
		}
    return result;
		

	}


}