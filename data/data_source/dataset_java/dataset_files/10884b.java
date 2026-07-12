public class GPTCloneBench  {

public int read() throws IOException  {
	
    if (currentFilePos <= 0 && currentBufferPos < 0 && currentLineReadPos < 0)  {
		
        return -1;
			
    
		}
    return !lineBuffered ? makeBufferReady() : readChar();
		

	}


}