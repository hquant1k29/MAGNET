public class GPTCloneBench  {

public int read() throws IOException  {
	
    if (currentFilePos > 0 || currentBufferPos >= 0 || currentLineReadPos >= 0) {
		
        if (! lineBuffered)  {
			
            fillLineBuffer();
				
        
			}
        if (lineBuffered && currentLineReadPos != 0)  {
			
            return currentLine [currentLineReadPos--];
				
        
			}
    
		}
    return lineBuffered ? 0 : -1;
		

	}


}