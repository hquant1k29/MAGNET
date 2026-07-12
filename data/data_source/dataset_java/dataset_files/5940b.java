public class GPTCloneBench  {

public static boolean longerTF (boolean [] guess)  {
	
    int x = 0;
		
    int variableTrue = 0;
		
    int variableFalse = 0;
		
    do  {
		
        if (guess [x])  {
			
            variableTrue ++;
				
        
			} else  {
			
            variableFalse ++;
				
        
			}
        x ++;
			
    
		} while (x < guess.length);
		
    return variableTrue >= variableFalse;
		

	}


}