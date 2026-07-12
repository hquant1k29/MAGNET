public class GPTCloneBench  {

 public int [] solution (String S, int [] P, int [] Q)  {
	
    int N = S.length ();
		
    int M = P.length;
		
    int [] result = new int [M];
		
    int[] lastOccurancesArray = new int[3];
		
    Map<Character, Integer> characterIndexMap = new HashMap<Character, Integer>();
		
    characterIndexMap.put('A', 0);
		
    characterIndexMap.put('C', 1);
		
    characterIndexMap.put('G', 2);
		
    for (int i = N - 1;
		 i >= 0;
		 i--)  {
		
        char c = S.charAt(i);
			
        if (characterIndexMap.containsKey(c))  {
			
            lastOccurancesArray[characterIndexMap.get(c)] = i;
				  
        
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
			
            int lastOccurence = lastOccurancesArray[n];
				
            if (lastOccurence <= endIndex && lastOccurence >= startIndex)  {
				
                minimum = n + 1;
					
            
				}
        
			}
        result[i] = minimum;
			
    
		}
    return result;
		

	}


}