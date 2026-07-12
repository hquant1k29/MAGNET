public class GPTCloneBench  {

public int [] solution (String S, int [] P, int [] Q)  {
	
    int N = S.length ();
		
    int M = P.length;
		
    int [] result = new int [M];
		
    lastOccurrencesMap = new int [3] [N];
		
    int lastA = - 1;
		
    int lastC = - 1;
		
    int lastG = - 1;
		
    for (int iterator = 0;
		
    iterator < N;
		 iterator ++)  {
		
        char currentCharacter = S.charAt (iterator);
			
        if (currentCharacter == 'A')  {
			
            lastA = iterator;
				
        
			} else if (currentCharacter == 'C')  {
			
            lastC = iterator;
				
        
			} else if (currentCharacter == 'G')  {
			
            lastG = iterator;
				
        
			}
        lastOccurrencesMap [0] [iterator] = lastA;
			
        lastOccurrencesMap [1] [iterator] = lastC;
			
        lastOccurrencesMap [2] [iterator] = lastG;
			
    
		}
    for (int index = 0;
		
    index < M;
		 index ++)  {
		
        int startIndex = P [index];
			
        int endIndex = Q [index];
			
        int minimum = 4;
			
        for (int n = 0;
			
        n < 3;
			 n ++)  {
			
            int lastOccurence = getLastNucleotideOccurrence (startIndex, endIndex, n);
				
            if (lastOccurence != 0)  {
				
                minimum = n + 1;
					
                break;
					
            
				}
        
			}
        result [index] = minimum;
			
    
		}
    return result;
		

	}


}