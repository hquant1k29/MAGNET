public class GPTCloneBench  {

public int read() throws IOException  {
	
    boolean lineEmpty = currentFilePos <= 0 && currentBufferPos < 0 && currentLineReadPos < 0;
		
    if (lineEmpty)
        return -1;
		
    else
        lineBuffered = currentLineReadPos != 0 || doFillLineBuffer();
		    return lineBuffered ? currentLine[currentLineReadPos--] : 0;
		

	}


}