public class GPTCloneBench  {

public int read () throws IOException  {
	
    if (currentFilePos <= 0 && currentBufferPos < 0 && currentLineReadPos < 0)  {
		
        return - 1;
			
    
		}    fillLineBuffer();
		
    if (lineBuffered)  {
		
        if (currentLineReadPos > 0)
            return currentLine[currentLineReadPos--];
			
        else  {
			
            lineBuffered = false;
				
            return 0;
				
        
			}
    
		}
    return 0;
		

	}


}