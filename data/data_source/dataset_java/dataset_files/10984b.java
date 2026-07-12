public class GPTCloneBench  {

public int read() throws IOException  {
	
    if (currentPos < currentLineEnd)  {
		
        in.seek(currentPos++);
			
        return in.readByte();
			
    
		} else  {
		
        return handleEOF();
			
    
		}

	}


}