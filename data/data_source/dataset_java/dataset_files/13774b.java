public class GPTCloneBench  {

 public int [] solution (String S, int [] P, int [] Q)  {
	
    int N = S.length ();
		
    int M = P.length;
		
    int [] result = new int [M];
		
    lastOccurrencesMap = new HashMap<Character, Integer>();
		
    Set <Character> characterSet = new HashSet<Character>();
		
    characterSet.add('A');
		
    characterSet.add('C');
		
    characterSet.add('G');
		
    for (int i = 0;
		 i < N;
		 i++)  {
		
        char c = S.charAt(i);
			
        if (characterSet.contains(c))  {
			
            if (lastOccurrencesMap.containsKey(c)) 
                lastOccurrencesMap.put(c, i);
				
        
			}
    
		}
    for (int i = 0;
		 i < M;
		 i++)  {
		
        int startIndex = P[i];
			
        int endIndex = Q[i];
			
        int minimum = 4;
			
        if (lastOccurrencesMap.containsKey('A'))  {
			
            int lastOccurenceA = lastOccurrencesMap.get('A');
				
            if (lastOccurenceA >= startIndex && lastOccurenceA <= endIndex) 
               minimum = 1;
				
        
			}
        if (lastOccurrencesMap.containsKey('C') && minimum > 1)  {
			
            int lastOccurenceC = lastOccurrencesMap.get('C');
				
            if (lastOccurenceC >= startIndex && lastOccurenceC <= endIndex) 
                minimum = 2;
				
        
			} 
        if (lastOccurrencesMap.containsKey('G') && minimum > 2)  {
			
            int lastOccurenceG = lastOccurrencesMap.get('G');
				
            if (lastOccurenceG >= startIndex && lastOccurenceG <= endIndex) 
                minimum = 3;
				
        
			}
        result[i] = minimum;
			
    
		}
    return result;
		

	}


}