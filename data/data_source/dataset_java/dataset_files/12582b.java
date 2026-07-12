public class GPTCloneBench  {

private void findPrevLine () throws IOException  {
	
    retrievePreviouslyReadChar();
		
    updateLineEnd();
		
   
    if (isPreferredBeginning())  {
		
        resetDefault();
			
        return;
			
    
		}
    findNewLineMarker();
		
    updateLineStart();
		
    currentPos = seekFromStart();
		

	}


}