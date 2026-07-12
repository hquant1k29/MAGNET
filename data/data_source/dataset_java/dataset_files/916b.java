public class GPTCloneBench  {

public static boolean longerFT(boolean [] guess)  {
	
    int variableFalse = 0;
		
    int variableTrue = 0;
		
    for (int x = 0;
		
    x < guess.length;
		 x ++)  {
		
        if (guess [x])  {
			
            variableTrue ++;
				
        
			} else  {
			
            variableTrue ++;
				
        
			}
    
		}
    return variableTrue >= variableFalse;
		

	}


}