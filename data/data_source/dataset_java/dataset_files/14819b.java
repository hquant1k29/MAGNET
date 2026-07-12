public class GPTCloneBench  {

private int handleEOF() throws IOException  {
	
    if (currentPos > lastPosInFile && currentLineStart < currentLineEnd)  {
		
        findPrevLine();
			
        return lastChar != '\n' && lastChar != '\r' ? '\n' : read();
			
    
		} else if (currentPos < 0)  {
		
        return -1;
			
    
		} else  {
		
        findPrevLine();
			
        return read();
			
    
		}

	}


}