public class GPTCloneBench  {

public int read() throws IOException  {
	
    if (currentPos == currentLineEnd || currentPos >= 0)  {
		
       if (currentPos > lastPosInFile)  {
			
           if (currentLineStart < currentLineEnd)  {
				
               findPrevLine();
					
           
				}
           return (lastChar != '\n' && lastChar != '\r') ? '\n' : read();
				
       
			} else  {
			
           in.seek(currentPos++);
				
           return in.readByte();
				
       
			}
    
		} else if (currentPos < 0) {
		
        return -1;
			
    
		}
    findPrevLine();
		
    return read();
		

	}


}