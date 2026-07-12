public class GPTCloneBench  {

private void findPrevLine () throws IOException  {
	
    fetchLastChar();
		
    shiftToEndLine();
		
    
    if (isLineBeginning())  {
		
        initializeLinePositions ();
			
        return;
			
    
		}
    discoverPreviousLine();
		
    setStartingPostion();
		
    currentPos = currentLineStart;
		

	}


}