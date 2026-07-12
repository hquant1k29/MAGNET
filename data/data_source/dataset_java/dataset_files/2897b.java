public class GPTCloneBench  {

  public static boolean longerTF (boolean [] guess)  {
	
    int countTrue = 0;
		
    int countFalse = 0;
		
    for (boolean g: guess)  {
		
        if (g)  {
			
            countTrue ++;
				
        
			} else  {
			
            countFalse ++;
				
        
			}
    
		}
    return countTrue >= countFalse;
		

	}


}