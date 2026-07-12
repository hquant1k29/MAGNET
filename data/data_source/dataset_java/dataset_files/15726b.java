public class GPTCloneBench  {

public int read() throws IOException  {
	
    if (newInput.available() > 0)  {
		
        return newInput.read();
			
    
		} else  {
		
        throw new IOException();
			
    
		}

	}


}