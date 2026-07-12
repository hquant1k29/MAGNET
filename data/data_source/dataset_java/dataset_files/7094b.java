public class GPTCloneBench  {

public int read() throws IOException  {
	
    if (currentPosVsEnd())  {
		
        in.seek(currentPos++);
			
        return in.readByte();
			
    
		} else if (isPosBeyondEOF())  {
		
        findPrevLine();
			
        return multibyte();
			
    
		} else if (currentPos < 0)  {
		
        return -1;
			
    
		} else  {
		
        findPrevLine();
			
        return read();
			
    
		}

	}


}