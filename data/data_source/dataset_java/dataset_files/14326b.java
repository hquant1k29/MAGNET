public class GPTCloneBench  {

public int read() throws IOException  {
	
    if (currentFilePos > 0 || currentBufferPos >= 0 || currentLineReadPos >= 0)  {
		
        if (!lineBuffered) {
			
            fillLineBuffer();
				
            return currentLine[currentLineReadPos--];
				
        
			} else if (currentLineReadPos != 0) {
			
            return currentLine[currentLineReadPos--];
				
        
			}        return 0;
			
    
		}
    
    return -1;
		

	}


}