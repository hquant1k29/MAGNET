public class GPTCloneBench  {

public int read() throws IOException  {
	
    if (currentFilePos <= 0 && currentBufferPos < 0 && currentLineReadPos < 0)  {
		
        return -1;
			
    
		} else if(!lineBuffered)  {
		
        fillLineBuffer();
			
        return currentLine[currentLineReadPos--];
			
    
		} else if(lineBuffered && currentLineReadPos == 0)  {
		
        lineBuffered = false;
			
        return currentLine[currentLineReadPos--];
			
    
		}
    
    return 0;
		        

	}


}