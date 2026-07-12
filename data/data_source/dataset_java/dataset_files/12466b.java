public class GPTCloneBench  {

private void findPrevLine () throws IOException  {
	
    rewindToLastPos();
		
    mirrorLineStart();
		
   
    if (isFirstLine())  {
		
        initializeIndices();
			
        return;
			
    
		}
    filePointerFromLineStart();
		
    updatePosWithStart();
		

	}


}