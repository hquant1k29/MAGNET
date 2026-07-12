public class GPTCloneBench  {

public int read () throws IOException  {
	
    if (currentFilePos <= 0 && currentBufferPos < 0 && currentLineReadPos < 0)  {
		
        return - 1;
			
    
		}
    if (! lineBuffered)  {
		
        fillLineBuffer ();
			
    
		}
    if (lineBuffered)  {
		
        boolean stopLineBuffer = (currentLineReadPos == 0);
			
        int line = currentLine [currentLineReadPos --];
			
        lineBuffered = ! stopLineBuffer;
			
        return line;
			
    
		}
    return 0;
		

	}


}