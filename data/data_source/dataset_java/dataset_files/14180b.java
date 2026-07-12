public class GPTCloneBench  {

public int read() throws IOException  {
	
    if (currentFilePos > 0 || currentBufferPos >= 0 || currentLineReadPos >= 0) {
		
        safeFillLineBuffer();
			
        if (currentLineReadPos == 0) 
            lineBuffered = false;
			
        return lineBuffered ? currentLine [currentLineReadPos--] : 0;
			
    
		}
    return -1;
		

	}


}