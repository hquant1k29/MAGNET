public class GPTCloneBench  {

private void findPrevLine () throws IOException  {
	
    startFromPreviousChar();
		
    reflectLineStartToEnd();
		
    
    if (atZeroLineEnd())  {
		
        redefinePositions();
			
        return;
			
    
		}
    findFilePosition();
		
    setLineStartCurrentPos();
		

	}


}