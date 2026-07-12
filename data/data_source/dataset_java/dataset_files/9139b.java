public class GPTCloneBench  {

 public static boolean longerTF (boolean [] guess)  {
	
    int trueCount = 0;
		
    int falseCount = 0;
		
    int index = 0;
		
    while(index<guess.length)  {
		
        if (guess[index])  {
			
            trueCount++;
				
        
			}
        else  {
			
            falseCount++;
				
        
			}
        index++;
			
    
		}
    boolean outcome = trueCount >= falseCount;
		 
    return outcome;
		 

	}


}