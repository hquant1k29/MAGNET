public class GPTCloneBench  {

private void findPrevLine () throws IOException  {
	
    if (lastChar == - 1)  {
		
        in.seek (lastPosInFile);
			
        lastChar = in.read ();
			
    
		}
    currentLineEnd = currentLineStart;
		
    if (currentLineEnd <= 0)  {
		
        resetLineIndices();
			
        return;
			
    
		}
    calculateFilePointers ();
		
    extractCurrentPositions ();
		

	}


}