public class GPTCloneBench  {

private void findPrevLine () throws IOException  {
	
    locateCharBackwards();
		
    shiftToLineStart();
		
   
    if (currentLineEnd == 0)  {
		
        resetLines();
			
        return;
			
    
		}
    identifyLineBoundary();
		
    setLineStart();
		
    matchPosWithStart();
		

	}


}