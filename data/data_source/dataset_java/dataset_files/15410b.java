public class GPTCloneBench  {

public int read() throws IOException  {
	
    if (currentPos == currentLineEnd)  {
		
        findPrevLine();
			
        return read();
			
    
		} else if (currentPos > lastPosInFile)  {
		
        if (currentLineStart < currentLineEnd)  {
			
            findPrevLine();
				
        
			}
        return currentPos < 0 ? -1 : (lastChar == '\n' || lastChar == '\r') ? read() : '\n';
			
    
		} else  {
		
        in.seek(currentPos++);
			
        return in.readByte();
			
    
		}

	}


}