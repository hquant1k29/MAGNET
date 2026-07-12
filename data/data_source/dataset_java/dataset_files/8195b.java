public class GPTCloneBench  {

 public static boolean longerTF (boolean [] guess)  {
	
    boolean longerTF = false;
		
    int trueCount = 0;
		
    int falseCount = 0;
		
    for (int i=0;
		 i<guess.length;
		 i++)  {
		
        if (guess[i])  {
			
            trueCount++;
				
        
			} else  {
			
            falseCount++;
				
        
			}
        if (trueCount == falseCount) {
			
            longerTF = true;
				 
        
			} 
    
		}
    return longerTF;
		

	}


}