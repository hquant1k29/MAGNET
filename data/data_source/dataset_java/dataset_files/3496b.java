public class GPTCloneBench  {

public static boolean longerTF (boolean [] guess)  {
	
    int counterTrue = 0;
		
    int counterFalse = 0;
		
    for (int x = 0;
		
    x < guess.length;
		 x ++)  {
		
        if (guess [x])  {
			
            counterTrue ++;
				
        
			} else  {
			
            counterFalse ++;
				
        
			}
    
		}
    return counterTrue >= counterFalse;
		

	}


}