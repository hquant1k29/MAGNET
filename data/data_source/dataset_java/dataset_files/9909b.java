public class GPTCloneBench  {

public int read (char [] cbuf, int off, int len) throws IOException  {
	
    int read = super.read (cbuf, off, len);
		
    if (read == - 1)  {
		
        return - 1;
			
    
		}
    int pos = off;
		
    for (int readPos = off;
		 readPos < off + read;
		 readPos ++)  {
		
        if (cbuf[readPos] != '@')  {
			
            cbuf[pos] = cbuf[readPos];
				
            pos++;
				
        
			}
    
		}
    return pos - off;
		

	}


}