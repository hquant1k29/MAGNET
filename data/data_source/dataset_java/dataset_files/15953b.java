public class GPTCloneBench  {

public int read() throws IOException  {
	
    return (!lineBuffered ? (currentFilePos <= 0 && currentBufferPos < 0 && currentLineReadPos < 0 ? -1 : fillLineBuffer()) : (currentLineReadPos == 0 ? (lineBuffered = false) : currentLine[currentLineReadPos--]));
		

	}


}