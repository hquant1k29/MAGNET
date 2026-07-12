public class GPTCloneBench  {

  public static boolean longerTF (boolean [] guess)  {
	
    int trueVar = 0;
		
    int falseVar = 0;
		
    int counter = 0;
		
    while (counter < guess.length)  {
		
        if (guess [counter])  {
			
            trueVar++;
				
        
			} else  {
			
            falseVar++;
				
        
			}
        if (trueVar > falseVar)  {
			
            break;
				
        
			}
        counter++;
			
    
		}
    return trueVar >= falseVar;
		

	}


}