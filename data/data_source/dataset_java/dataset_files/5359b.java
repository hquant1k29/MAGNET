public class GPTCloneBench  {

 public int maxBlock (String str)  {
	
int greatestLength = 0;
		
    int sequenceLength = 0;
		 
    char predecessor = ' ';
		 
    for (int a = 0;
		 a < str.length();
		 a++)  {
		
        char current = str.charAt(a);
			 
        if (predecessor == current)  {
			 
            sequenceLength++;
				 
            if (sequenceLength > greatestLength)  {
				
                greatestLength = sequenceLength;
					 
            
				}
        
			} else  {
			 
            sequenceLength = 0;
				
            if (sequenceLength > greatestLength)  {
				
                greatestLength = sequenceLength;
					 
            
				}
        
			}
        predecessor = current;
			 
    
		} 
    return greatestLength;
		

	}


}