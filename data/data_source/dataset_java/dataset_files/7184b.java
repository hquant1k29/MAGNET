public class GPTCloneBench  {

public int read() throws IOException  {
	
    if (currentFilePos <= 0 && currentBufferPos < 0 && currentLineReadPos < 0)  {
		
        return - 1;
			
    
		}    if (!lineBuffered)  {
		
        fillLineBuffer();
			
        return currentLine[currentLineReadPos --];
			
    
		}    return lineBuffered ? currentLine[currentLineReadPos--] : 0;
		

	}


}