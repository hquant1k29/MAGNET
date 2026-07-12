public class GPTCloneBench  {

public int read() throws IOException  {
	
    boolean empty = currentFilePos <= 0 && currentBufferPos < 0 && currentLineReadPos < 0;
		
    boolean bufferReady = lineBuffered && currentLineReadPos != 0;
		
    return empty ? -1 : (!bufferReady ? fillLineBuffer() : currentLine[currentLineReadPos--]);
		

	}


}