public class GPTCloneBench  {

public int read5(char [] cbuf, int off, int len) throws IOException  {
	
    int read = super.read(cbuf, off, len);
		
    if (read == -1) return -1;
		
    int pos = off;
		
    int i = off;
		
    while (i < off+read)  {
		
        if (cbuf[i] != '@')  {
			
            cbuf[pos++] = cbuf[i];
				
        
			}
        i++;
			
    
		}
    return pos - off;
		

	}


}