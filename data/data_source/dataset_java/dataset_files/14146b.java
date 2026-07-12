public class GPTCloneBench  {

public int read() throws IOException  {
	
    if (currentFilePos <= 0 && currentBufferPos < 0 && currentLineReadPos < 0) {
		
        return -1;
			
    
		}
    lineBuffered = currentLineReadPos != -1;
		
    fillLineBuffer();
		
    lineBuffered = currentLineReadPos > 0;
		
    return lineBuffered ? currentLine[currentLineReadPos--] : 0;
		

	}


}