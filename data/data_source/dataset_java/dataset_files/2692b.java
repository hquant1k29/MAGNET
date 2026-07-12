public class GPTCloneBench  {

private void findPrevLine() throws IOException  {
	
    if (lastChar == -1)  {
		
        in.seek(lastPosInFile);
			
        lastChar = in.readByte();
			
    
		}
    currentLineEnd = currentLineStart;
		
    if (currentLineEnd == 0)  {
		
        currentPos = -1;
			
        currentLineStart = -1;
			
        currentLineEnd = -1;
			
        return;
			
    
		}
    long pointerInFile = currentLineStart - 1;
		
    while (true)  {
		
        pointerInFile--;
			
        if (pointerInFile < 0)  {
			
            break;
				
        
			}
        in.seek(pointerInFile);
			
        int readChar = in.readByte();
			        if (readChar == 0xA && pointerInFile != lastPosInFile)  {
			
            break;
				
        
			}
    
		}
    currentPos = pointerInFile + 1;
		
    currentLineStart = currentPos;
		

	}


}