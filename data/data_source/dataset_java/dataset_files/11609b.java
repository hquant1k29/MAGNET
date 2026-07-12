public class GPTCloneBench  {

public int read4(char [] cbuf, int off, int len, char unwanted) throws IOException  {
	
    int read = super.read(cbuf, off, len);
		
    if (read == -1) return -1;
		
    int pos = off;
		
    for (int i = off;
		 i < off+read;
		 i++)  {
		
        if (cbuf[i] != unwanted)  {
			
            cbuf[pos++] = cbuf[i];
				
        
			}
    
		}
    return pos - off;
		

	}


}