public class GPTCloneBench  {

private void findPrevLine () throws IOException  {
	
    loadLastCharacter();
		
    wrapLineEndToStart();
		
    if (currentLineEnd == 0)  {
		
        resetCurrentLine();
			
        currentPos = - 1;
			
        return;
			
    
		}
    findFilePointer ();
		
    setCurrentLine();
		
    currentPos = currentLineStart;
		

	}


}