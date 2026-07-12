public class GPTCloneBench  {

private void findPrevLine () throws IOException  {
	
    loadLastCharIfInvalid();
		
    replicateLineStart();
		
   
    if (isStartOfLine())  {
		
        reset();
			
        return;
			
    
		}
    getPreviousLineEnd();
		
    alignStartAndCurrentPos();
		

	}


}