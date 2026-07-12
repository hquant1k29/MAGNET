public class GPTCloneBench  {

 public int read() throws IOException  {
	
	if (currentFilePos <= 0 && currentBufferPos < 0 && currentLineReadPos < 0)  {
		
		return -1;
			
	
		}
	if (lineBuffered == false)  {
		
		fillLineBuffer();
			
	
		}
	if (lineBuffered == true)  {
		
		if (currentLineReadPos == 0)  {
			
			lineBuffered = false;
				
		
			}
		int character = (int) currentLine[currentLineReadPos];
			
		currentLineReadPos--;
			
		return character;
			
	
		}
	return 0;
		

	}


}