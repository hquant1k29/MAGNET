public class GPTCloneBench  {

public static boolean longerTF (boolean [] guess)  {
	
    int x = 0;
		
    int variableTrue = 0;
		
    int variableFalse = 0;
		
    while (x < guess.length)  {
		
        if (guess [x])  {
			
            variableTrue ++;
				
        
			} else  {
			
            variableFalse ++;
				
        
			}
        x ++;
			
    
		}
    return variableTrue >= variableFalse;
		

	}


}