public class GPTCloneBench  {

public int read9(char [] cbuf, int off, int len) throws IOException  {
	
    int read = super.read(cbuf, off, len);
		
    if (read == -1) return -1;
		
    int pos = off;
		
    for (int i = off;
		 i < off+read;
		 i++)  {
		
        if (cbuf[i] != '_')  {
			
            cbuf[pos++] = cbuf[i];
				
        
			}
    
		}
    return pos - off;
		

	}


}