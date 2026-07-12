public class GPTCloneBench  {

public int read () throws IOException  {
	
    if (currentFilePos <= 0 && currentBufferPos < 0 && currentLineReadPos < 0)  {
		
        return - 1;
			
    
		}
    if (! lineBuffered)  {
		
        fillLineBuffer ();
			
    
		}
    if (lineBuffered)  {
		
        int currentCharacter = currentLine [currentLineReadPos --];
			
        if (currentLineReadPos == 0)  {
			
            lineBuffered = false;
				
        
			}
        else  {
			
            return currentCharacter;
				
        
			}
    
		}
    return 0;
		

	}


}