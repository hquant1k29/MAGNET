public class GPTCloneBench  {

private int findNextLine() throws IOException  {
	
    findPrevLine();
		
    if (lastChar != '\n' && lastChar != '\r')  {
		
        return '\n';
			
    
		} else  {
		
        return read();
			
    
		}

	}


}